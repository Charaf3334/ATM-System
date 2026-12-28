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
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.example.banking.model.ResponseSchemas;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

@Tag(name = "Transactions")
@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/transactions")
public class TransactionsController {

	private final TransactionsService transactionsService;

	public TransactionsController(TransactionsService transactionsService) {
		this.transactionsService = transactionsService;
	}

	@ApiResponse(responseCode = "200", description = "Operation done", content = @Content(schema = @Schema(implementation = ResponseSchemas.Operation.class)))
	@ApiResponse(responseCode = "400", description = "Request rejected, see message", content = @Content(schema = @Schema(implementation = ResponseSchemas.TransactionError.class)))
	@ApiResponse(responseCode = "401", description = "Missing or invalid token", content = @Content)
	@Operation(summary = "Deposit money")
	@PostMapping("/deposit")
	public ResponseEntity<Map<String, Object>> deposit(@Parameter(hidden = true) @RequestAttribute UUID accountId, @RequestBody MoneyRequest request) {
		return this.transactionsService.deposit(accountId, request.amount(), request.idempotencyKey());
	}

	@ApiResponse(responseCode = "200", description = "Operation done", content = @Content(schema = @Schema(implementation = ResponseSchemas.Operation.class)))
	@ApiResponse(responseCode = "400", description = "Request rejected, see message", content = @Content(schema = @Schema(implementation = ResponseSchemas.TransactionError.class)))
	@ApiResponse(responseCode = "401", description = "Missing or invalid token", content = @Content)
	@Operation(summary = "Withdraw money")
	@PostMapping("/withdraw")
	public ResponseEntity<Map<String, Object>> withdraw(@Parameter(hidden = true) @RequestAttribute UUID accountId, @RequestBody MoneyRequest request) {
		return this.transactionsService.withdraw(accountId, request.amount(), request.idempotencyKey());
	}

	@ApiResponse(responseCode = "200", description = "Operation done", content = @Content(schema = @Schema(implementation = ResponseSchemas.Operation.class)))
	@ApiResponse(responseCode = "400", description = "Request rejected, see message", content = @Content(schema = @Schema(implementation = ResponseSchemas.TransactionError.class)))
	@ApiResponse(responseCode = "401", description = "Missing or invalid token", content = @Content)
	@Operation(summary = "Transfer to another account")
	@PostMapping("/transfer")
	public ResponseEntity<Map<String, Object>> transfer(@Parameter(hidden = true) @RequestAttribute UUID accountId, @RequestBody TransferRequest request) {
		return this.transactionsService.transfer(accountId, request.toAccountNumber(), request.amount(), request.idempotencyKey());
	}

	@ApiResponse(responseCode = "200", description = "Transaction list", content = @Content(schema = @Schema(implementation = ResponseSchemas.History.class)))
	@ApiResponse(responseCode = "401", description = "Missing or invalid token", content = @Content)
	@Operation(summary = "Get transaction history")
	@GetMapping("/history")
	public ResponseEntity<Map<String, Object>> history(@Parameter(hidden = true) @RequestAttribute UUID accountId) {
		return this.transactionsService.history(accountId);
	}

}