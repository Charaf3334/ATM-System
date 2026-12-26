package com.example.banking.model;

import java.math.BigDecimal;

public record TransferRequest(String toAccountNumber, BigDecimal amount, String idempotencyKey) {

	public TransferRequest {
		if (toAccountNumber != null)
			toAccountNumber = toAccountNumber.trim();
		if (idempotencyKey != null)
			idempotencyKey = idempotencyKey.trim();
	}

}