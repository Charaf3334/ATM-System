package com.example.banking.model;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.util.List;

public final class ResponseSchemas {

	public record Error(@Schema(example = "false") boolean success, String message) {}

	public record TransactionError(@Schema(example = "false") boolean success, String message, @Schema(description = "Only sent on insufficient balance") BigDecimal balance) {}

	public record Created(boolean success, String message, String account_number, String card_number, String pin, String token) {}

	public record Login(boolean success, String message, String token) {}

	public record MyAccount(boolean success, String account_number, String account_owner, String card_number, BigDecimal balance) {}

	public record Operation(boolean success, String message, BigDecimal balance) {}

	public record History(boolean success, List<HistoryItem> history) {}

	public record HistoryItem(
			@Schema(allowableValues = {"DEPOSIT", "WITHDRAWAL", "TRANSFER"}) String type,
			@Schema(description = "Negative when money leaves the account") BigDecimal amount,
			@Schema(format = "date-time") String date,
			@Schema(description = "Transfers only", allowableValues = {"SENT", "RECEIVED"}) String direction,
			@Schema(description = "Transfers only") String name,
			@Schema(description = "Transfers only") String account_number) {}

	public record Health(boolean success, String message, @Schema(example = "3:45:10 PM") String time) {}
}