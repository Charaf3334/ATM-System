package com.example.banking.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.banking.model.AmountRequest;
import com.example.banking.service.AtmService;
import java.util.Map;

@RestController
@RequestMapping("/atm")
public class AtmController {

	private final AtmService atmService;

	public AtmController(AtmService atmService) {
		this.atmService = atmService;
	}

	@GetMapping("/my-balance")
	public ResponseEntity<Map<String, Object>> myBalance() {
		return this.atmService.myBalance();
	}

	@PostMapping("/deposit")
	public ResponseEntity<Map<String, Object>> deposit(@RequestBody AmountRequest request) {
		return this.atmService.deposit(request.amount());
	}

	@PostMapping("/withdraw")
	public ResponseEntity<Map<String, Object>> withdraw(@RequestBody AmountRequest request) {
		return this.atmService.withdraw(request.amount());
	}
}
