package com.example.whatsapp.metrics;

import org.springframework.context.annotation.Configuration;

@Configuration
public class MetricsConfig {
    // No custom configuration needed.
    // Micrometer + Actuator will auto-expose metrics at /actuator/prometheus
}
