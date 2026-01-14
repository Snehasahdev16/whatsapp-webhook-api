package com.example.whatsapp.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.Map;

@RestController
public class HealthController {

    @Value("${WEBHOOK_SECRET:}")
    private String secret;

    @GetMapping("/health/live")
    public Map<String, String> live() {
        return Collections.singletonMap("status", "live");
    }

    @GetMapping("/health/ready")
    public ResponseEntity<Map<String, String>> ready() {
        if (secret == null || secret.trim().isEmpty()) {
            return ResponseEntity.status(503).build();
        }
        return ResponseEntity.ok(Collections.singletonMap("status", "ready"));
    }
}

