package com.example.banking.service;

import java.security.SecureRandom;
import java.util.Map;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.banking.model.Account;
import com.example.banking.model.Card;
import com.example.banking.repositories.AccountRepository;
import com.example.banking.repositories.CardRepository;

@Service
public class AccountService {

	private final ResponseService response;
	private final AccountRepository accounts;
	private final CardRepository cards;
	private final JwtService jwt;
	private final SecureRandom random = new SecureRandom();
	private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

	public AccountService(ResponseService response, AccountRepository accounts, CardRepository cards, JwtService jwt) {
		this.response = response;
		this.accounts = accounts;
		this.cards = cards;
		this.jwt = jwt;
	}

	private String generateNumber() {
		return String.format("%016d", random.nextLong(10_000_000_000_000_000L));
	}

	@Transactional
	public ResponseEntity<Map<String, Object>> createAccount(String ownerName) {
		if (accounts.existsByOwnerName(ownerName))
			return response.json(HttpStatus.BAD_REQUEST, false, Map.of("message", "This owner already has an account!"));
		Account account = new Account();
		account.setOwnerName(ownerName);
		account.setAccountNumber(generateNumber());
		accounts.save(account);
		String pin = String.format("%04d", random.nextInt(10000));
		Card card = new Card();
		card.setAccount(account);
		card.setCardNumber(generateNumber());
		card.setPinHash(encoder.encode(pin));
		cards.save(card);
		String token = jwt.createToken(account.getId().toString());
		return response.json(HttpStatus.CREATED, true, Map.of("message", "Your account has been created successfully", "account_number", account.getAccountNumber(), "card_number", card.getCardNumber(), "pin", pin, "token", token));
	}

	@Transactional
	public ResponseEntity<Map<String, Object>> logToAccount(String cardNumber, String pin) {
		Card card = cards.findByCardNumber(cardNumber).orElse(null);
		if (card == null)
			return response.json(HttpStatus.UNAUTHORIZED, false, Map.of("message", "Wrong card number or PIN"));
		if (card.getFailedAttempts() >= 3)
			return response.json(HttpStatus.UNAUTHORIZED, false, Map.of("message", "Card is blocked"));
		if (!encoder.matches(pin, card.getPinHash()))
		{
			int currentCardFailedAttempts = card.getFailedAttempts();
			card.setFailedAttempts(currentCardFailedAttempts + 1);
			cards.save(card);
			return response.json(HttpStatus.UNAUTHORIZED, false, Map.of("message", "Wrong card number or PIN"));
		}
		card.setFailedAttempts(0);
		cards.save(card);
		String token = jwt.createToken(card.getAccount().getId().toString());
		return response.json(HttpStatus.OK, true, Map.of("message", "Logged to your account successfully", "token", token));
	}

	public ResponseEntity<Map<String, Object>> myAccount(UUID accountId) {
		Account account = accounts.findById(accountId).orElseThrow();
		Card card = cards.findByAccountId(accountId).get(0);
		return response.json(HttpStatus.OK, true, Map.of("account_number", account.getAccountNumber(), "card_number", card.getCardNumber()));
	}
}