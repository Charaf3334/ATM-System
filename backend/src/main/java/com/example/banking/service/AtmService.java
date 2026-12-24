package com.example.banking.service;

import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;

@Service
public class AtmService {
	
	private final ResponseService response;
	private BigDecimal balance;

	public AtmService(ResponseService response) {
		this.response = response;
		this.balance = BigDecimal.ZERO;
	}

	public synchronized ResponseEntity<Map<String, Object>> myBalance() {
		return response.json(HttpStatus.OK, true, Map.of("balance", balance));
	}

	public synchronized ResponseEntity<Map<String, Object>> deposit(BigDecimal amount) {
		if (amount == null || amount.signum() <= 0)
			return response.json(HttpStatus.BAD_REQUEST, false, Map.of("message", "Amount must be greater than 0"));
		balance = balance.add(amount);
		return response.json(HttpStatus.OK, true, Map.of("message", "Deposit successful", "balance", balance));
	}

	public synchronized ResponseEntity<Map<String, Object>> withdraw(BigDecimal amount) {
		if (amount == null || amount.signum() <= 0)
			return response.json(HttpStatus.BAD_REQUEST, false, Map.of("message", "Amount must be greater than 0"));
		if ((balance.subtract(amount)).signum() < 0)
			return response.json(HttpStatus.BAD_REQUEST, false, Map.of("message", "You dont have enough money left to withdraw", "balance", balance));
		balance = balance.subtract(amount);
		return response.json(HttpStatus.OK, true, Map.of("message", "Withdraw successful", "balance", balance));
	}

}
