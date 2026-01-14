package com.example.whatsapp.config;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Value("${WEBHOOK_SECRET:}")
    private String webhookSecret;

    @PostConstruct
    public void validate() {
        if (webhookSecret == null || webhookSecret.trim().isEmpty()) {
            throw new IllegalStateException("WEBHOOK_SECRET must be set");
        }
    }
}


