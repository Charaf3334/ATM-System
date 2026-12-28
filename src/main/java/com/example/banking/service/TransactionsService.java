package com.example.banking.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.banking.model.Account;
import com.example.banking.model.Entry;
import com.example.banking.model.Transaction;
import com.example.banking.model.TransactionType;
import com.example.banking.repositories.AccountRepository;
import com.example.banking.repositories.EntryRepository;
import com.example.banking.repositories.TransactionRepository;

@Service
public class TransactionsService {
	
	private final ResponseService response;
	private final AccountRepository accounts;
	private final TransactionRepository transactions;
	private final EntryRepository entries;

	public TransactionsService(ResponseService response, AccountRepository accounts, TransactionRepository transactions, EntryRepository entries) {
		this.response = response;
		this.accounts = accounts;
		this.transactions = transactions;
		this.entries = entries;
	}

	private boolean isValid(BigDecimal amount, String key) {
		if (amount == null || amount.signum() <= 0 || amount.scale() > 2)
			return false;
		return key != null && !key.isBlank() && key.length() <= 64;
	}

	private Transaction createTransaction(TransactionType type, String key) {
		Transaction transaction = new Transaction();
		transaction.setType(type);
		transaction.setIdempotencyKey(key);
		return this.transactions.save(transaction);
	}

	private void saveEntry(Transaction transaction, Account account, BigDecimal amount) {
		Entry entry = new Entry();
		entry.setTransaction(transaction);
		entry.setAccount(account);
		entry.setAmount(amount);
		this.entries.save(entry);
	}

	@Transactional
	public ResponseEntity<Map<String, Object>> deposit(UUID accountId, BigDecimal amount, String key) {
		if (!this.isValid(amount, key))
			return response.json(HttpStatus.BAD_REQUEST, false, Map.of("message", "Invalid request"));
		Account account = accounts.lockById(accountId);
		if (transactions.existsByIdempotencyKey(key))
			return response.json(HttpStatus.BAD_REQUEST, false, Map.of("message", "Operation already done"));
		Transaction transaction = this.createTransaction(TransactionType.DEPOSIT, key);
		this.saveEntry(transaction, account, amount);
		return response.json(HttpStatus.OK, true, Map.of("message", "Deposit operation done successfully", "balance", this.entries.balance(accountId)));
	}

	@Transactional
	public ResponseEntity<Map<String, Object>> withdraw(UUID accountId, BigDecimal amount, String key) {
		if (!this.isValid(amount, key))
			return response.json(HttpStatus.BAD_REQUEST, false, Map.of("message", "Invalid request"));
		Account account = accounts.lockById(accountId);
		if (transactions.existsByIdempotencyKey(key))
			return response.json(HttpStatus.BAD_REQUEST, false, Map.of("message", "Operation already done"));
		if (entries.balance(accountId).compareTo(amount) < 0)
			return response.json(HttpStatus.BAD_REQUEST, false, Map.of("message", "Insufficient balance to complete this transaction", "balance", this.entries.balance(accountId)));
		Transaction transaction = this.createTransaction(TransactionType.WITHDRAWAL, key);
		this.saveEntry(transaction, account, amount.negate());
		return response.json(HttpStatus.OK, true, Map.of("message", "Withdrawal operation done successfully", "balance", this.entries.balance(accountId)));
	}

	@Transactional
	public ResponseEntity<Map<String, Object>> transfer(UUID accountId, String toAccountNumber, BigDecimal amount, String key) {
		if (!this.isValid(amount, key))
			return response.json(HttpStatus.BAD_REQUEST, false, Map.of("message", "Invalid request"));
		Account sender = accounts.lockById(accountId);
		Account receiver = accounts.findByAccountNumber(toAccountNumber).orElse(null);
		if (receiver == null || receiver.getId().equals(accountId))
			return response.json(HttpStatus.BAD_REQUEST, false, Map.of("message", "Invalid recipient"));
		if (transactions.existsByIdempotencyKey(key))
			return response.json(HttpStatus.BAD_REQUEST, false, Map.of("message", "Operation already done"));
		if (entries.balance(accountId).compareTo(amount) < 0)
			return response.json(HttpStatus.BAD_REQUEST, false, Map.of("message", "Insufficient balance to complete this transaction", "balance", this.entries.balance(accountId)));
		Transaction transaction = this.createTransaction(TransactionType.TRANSFER, key);
		this.saveEntry(transaction, sender, amount.negate());
		this.saveEntry(transaction, receiver, amount);
		return response.json(HttpStatus.OK, true, Map.of("message", "Transfer operation done successfully", "balance", this.entries.balance(accountId)));
	}

	@Transactional(readOnly = true)
	public ResponseEntity<Map<String, Object>> history(UUID accountId) {
		List<Map<String, Object>> history = new ArrayList<>();
		for (Entry entry : this.entries.findByAccountIdOrderByIdDesc(accountId)) 
		{
			Transaction transaction = entry.getTransaction();
			Map<String, Object> data = new HashMap<>();
			data.put("type", transaction.getType());
			data.put("amount", entry.getAmount());
			data.put("date", transaction.getCreatedAt());
			if (transaction.getType() == TransactionType.TRANSFER) 
			{
				Entry other = this.entries.findByTransactionIdAndAccountIdNot(transaction.getId(), accountId);
				if (entry.getAmount().signum() < 0)
					data.put("direction", "SENT");
				else
					data.put("direction", "RECEIVED");
				data.put("name", other.getAccount().getOwnerName());
				data.put("account_number", other.getAccount().getAccountNumber());
			}
			history.add(data);
		}
		return response.json(HttpStatus.OK, true, Map.of("history", history));
	}
}
