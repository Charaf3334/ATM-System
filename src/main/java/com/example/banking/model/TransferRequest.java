package com.example.banking.model;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

public record TransferRequest(
	@Schema(example = "1234567890", requiredMode = Schema.RequiredMode.REQUIRED)
	String toAccountNumber,

	@Schema(example = "100.00", minimum = "0.01", requiredMode = Schema.RequiredMode.REQUIRED)
	BigDecimal amount,

	@Schema(description = "Unique per operation, reuse it only when retrying", example = "8a2e4c10-9d37-4b6f-a1c5-2e9b7f3d6c84", requiredMode = Schema.RequiredMode.REQUIRED)
	String idempotencyKey
) 
{

	public TransferRequest {
		if (toAccountNumber != null)
			toAccountNumber = toAccountNumber.trim();
		if (idempotencyKey != null)
			idempotencyKey = idempotencyKey.trim();
	}

}