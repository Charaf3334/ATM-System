package com.example.banking.controller;

import java.util.Map;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.banking.model.MoneyRequest;
import com.example.banking.model.TransferRequest;
import com.example.banking.service.TransactionsService;

@RestController
@RequestMapping("/transactions")
public class TransactionsController {
	
	private final TransactionsService transactionsService;

	public TransactionsController(TransactionsService transactionsService) {
		this.transactionsService = transactionsService;
	}

	@PostMapping("/deposit")
	public ResponseEntity<Map<String, Object>> deposit(@RequestAttribute UUID accountId, @RequestBody MoneyRequest request) {
		return this.transactionsService.deposit(accountId, request.amount(), request.idempotencyKey());
	}

	@PostMapping("/withdraw")
	public ResponseEntity<Map<String, Object>> withdraw(@RequestAttribute UUID accountId, @RequestBody MoneyRequest request) {
		return this.transactionsService.withdraw(accountId, request.amount(), request.idempotencyKey());
	}

	@PostMapping("/transfer")
	public ResponseEntity<Map<String, Object>> transfer(@RequestAttribute UUID accountId, @RequestBody TransferRequest request) {
		return this.transactionsService.transfer(accountId, request.toAccountNumber(), request.amount(), request.idempotencyKey());
	}

	@GetMapping("/history")
	public ResponseEntity<Map<String, Object>> history(@RequestAttribute UUID accountId) {
		return this.transactionsService.history(accountId);
	}

}
