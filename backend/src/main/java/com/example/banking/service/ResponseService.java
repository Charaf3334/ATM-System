package com.example.banking.service;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class ResponseService {

    public ResponseEntity<Map<String, Object>> json(HttpStatus status, boolean success, Map<String, ?> fields) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("success", success);
        body.putAll(fields);
        return ResponseEntity.status(status).body(body);
    }
}