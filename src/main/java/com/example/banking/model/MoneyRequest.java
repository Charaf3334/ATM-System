package com.example.banking.model;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

public record MoneyRequest(
	@Schema(example = "100.00", minimum = "0.01", requiredMode = Schema.RequiredMode.REQUIRED)
	BigDecimal amount,

	@Schema(description = "Unique per operation, reuse it only when retrying", example = "3f1c9a7e-5b2d-4e8a-9c41-7d6f0b2a1e55", requiredMode = Schema.RequiredMode.REQUIRED)
	String idempotencyKey
) 
{

	public MoneyRequest {
		if (idempotencyKey != null)
			idempotencyKey = idempotencyKey.trim();
	}

}