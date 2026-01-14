package com.example.whatsapp.config;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

@Configuration
public class DatabaseConfig {

    @Value("${DATABASE_URL}")
    private String databaseUrl;

    @PostConstruct
    public void init() throws Exception {
        try (Connection conn = DriverManager.getConnection(databaseUrl);
             Statement stmt = conn.createStatement()) {

            stmt.execute(
                    "CREATE TABLE IF NOT EXISTS messages (" +
                            "message_id TEXT PRIMARY KEY," +
                            "from_msisdn TEXT NOT NULL," +
                            "to_msisdn TEXT NOT NULL," +
                            "ts TEXT NOT NULL," +
                            "text TEXT," +
                            "created_at TEXT NOT NULL" +
                            ")"
            );

        }
    }
}
