package com.example.banking.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.banking.service.HealthService;
import java.util.Map;

@RestController
@RequestMapping("/health")
public class HealthController {
	
	private final HealthService healthService;

	public HealthController(HealthService healthService) {
		this.healthService = healthService;
	}

	@GetMapping
	public ResponseEntity<Map<String, Object>> serverHealth() {
		return this.healthService.serverHealth();
	}

}
