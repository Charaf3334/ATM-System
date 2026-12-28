package com.example.banking.model;

import io.swagger.v3.oas.annotations.media.Schema;

public record CreateAccountRequest(
    @Schema(example = "Jane Doe", requiredMode = Schema.RequiredMode.REQUIRED)
    String ownerName
) {}