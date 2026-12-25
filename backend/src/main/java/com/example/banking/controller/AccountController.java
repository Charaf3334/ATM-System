package com.example.banking.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.banking.service.AccountService;
import java.util.Map;
import java.util.UUID;
import com.example.banking.model.CreateAccountRequest;
import com.example.banking.model.LoginAccountRequest;

@RestController
@RequestMapping("/accounts")
public class AccountController {
	
	private final AccountService accountService;

	public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

	@PostMapping("/create-account")
	public ResponseEntity<Map<String, Object>> createAccount(@RequestBody CreateAccountRequest request) {
		return this.accountService.createAccount(request.ownerName());
	}

	@PostMapping("/login")
	public ResponseEntity<Map<String, Object>> logToAccount(@RequestBody LoginAccountRequest request) {
		return this.accountService.logToAccount(request.cardNumber(), request.pin());
	}

	@GetMapping("/my-account")
	public ResponseEntity<Map<String, Object>> myAccount(@RequestAttribute UUID accountId) {
		return this.accountService.myAccount(accountId);
	}
}
