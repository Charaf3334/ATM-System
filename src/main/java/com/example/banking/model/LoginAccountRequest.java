package com.example.banking.model;

import io.swagger.v3.oas.annotations.media.Schema;

public record LoginAccountRequest(
    @Schema(example = "4000123412341234", requiredMode = Schema.RequiredMode.REQUIRED) String cardNumber,
    @Schema(example = "1234", requiredMode = Schema.RequiredMode.REQUIRED) String pin
) {}