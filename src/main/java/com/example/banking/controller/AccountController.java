package com.example.banking.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.banking.service.AccountService;
import java.util.Map;
import java.util.UUID;
import com.example.banking.model.CreateAccountRequest;
import com.example.banking.model.LoginAccountRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.example.banking.model.ResponseSchemas;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

@Tag(name = "Accounts")
@SecurityScheme(name = "bearerAuth", type = SecuritySchemeType.HTTP, scheme = "bearer")
@RestController
@RequestMapping("/accounts")
public class AccountController {

	private final AccountService accountService;

	public AccountController(AccountService accountService) {
		this.accountService = accountService;
	}

	@ApiResponse(responseCode = "201", description = "Account created", content = @Content(schema = @Schema(implementation = ResponseSchemas.Created.class)))
	@ApiResponse(responseCode = "400", description = "Name missing or already used", content = @Content(schema = @Schema(implementation = ResponseSchemas.Error.class)))
	@Operation(summary = "Create an account")
	@PostMapping("/create-account")
	public ResponseEntity<Map<String, Object>> createAccount(@RequestBody CreateAccountRequest request) {
		return this.accountService.createAccount(request.ownerName());
	}

	@ApiResponse(responseCode = "200", description = "Logged in", content = @Content(schema = @Schema(implementation = ResponseSchemas.Login.class)))
	@ApiResponse(responseCode = "401", description = "Wrong credentials or card blocked", content = @Content(schema = @Schema(implementation = ResponseSchemas.Error.class)))
	@Operation(summary = "Log in with card number and PIN")
	@PostMapping("/login")
	public ResponseEntity<Map<String, Object>> logToAccount(@RequestBody LoginAccountRequest request) {
		return this.accountService.logToAccount(request.cardNumber(), request.pin());
	}

	@ApiResponse(responseCode = "200", description = "Account details", content = @Content(schema = @Schema(implementation = ResponseSchemas.MyAccount.class)))
	@ApiResponse(responseCode = "401", description = "Missing or invalid token", content = @Content)
	@Operation(summary = "Get my account", security = @SecurityRequirement(name = "bearerAuth"))
	@GetMapping("/my-account")
	public ResponseEntity<Map<String, Object>> myAccount(@Parameter(hidden = true) @RequestAttribute UUID accountId) {
		return this.accountService.myAccount(accountId);
	}
}