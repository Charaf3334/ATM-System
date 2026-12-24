package com.example.banking.service;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class HealthService {

	private final ResponseService response;

	public HealthService(ResponseService response) {
		this.response = response;
	}
	
	public ResponseEntity<Map<String, Object>> serverHealth() {
		String currentTime = LocalTime.now().format(DateTimeFormatter.ofPattern("h:mm:ss a", Locale.US));
		return response.json(HttpStatus.OK, true, Map.of("message", "ATM Server is up and running", "time", currentTime));
	}

}
