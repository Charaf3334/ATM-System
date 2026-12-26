package com.example.banking.model;

import java.math.BigDecimal;

public record MoneyRequest(BigDecimal amount, String idempotencyKey) {

	public MoneyRequest {
		if (idempotencyKey != null)
			idempotencyKey = idempotencyKey.trim();
	}

}