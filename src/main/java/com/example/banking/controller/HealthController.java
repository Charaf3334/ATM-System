package com.example.banking.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.banking.service.HealthService;
import java.util.Map;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.example.banking.model.ResponseSchemas;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

@Tag(name = "Health")
@RestController
@RequestMapping("/health")
public class HealthController {

	private final HealthService healthService;

	public HealthController(HealthService healthService) {
		this.healthService = healthService;
	}

	@ApiResponse(responseCode = "200", description = "Server is up", content = @Content(schema = @Schema(implementation = ResponseSchemas.Health.class)))
	@Operation(summary = "Check server health")
	@GetMapping
	public ResponseEntity<Map<String, Object>> serverHealth() {
		return this.healthService.serverHealth();
	}

}