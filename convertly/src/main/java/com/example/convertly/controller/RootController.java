package com.example.convertly.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class RootController {
    
    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> root() {
        Map<String, Object> response = Map.of(
            "message", "Convertly Unit Converter API",
            "version", "1.0.0",
            "documentation", "/swagger-ui.html",
            "health", "/api/v1/health",
            "endpoints", Map.of(
                "convert", "/api/v1/convert",
                "categories", "/api/v1/categories",
                "units", "/api/v1/units",
                "sample", "/api/v1/sample-payload"
            )
        );
        return ResponseEntity.ok(response);
    }
} 