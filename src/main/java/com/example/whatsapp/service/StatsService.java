package com.example.whatsapp.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.*;

@Service
public class StatsService {

    @Value("${DATABASE_URL}")
    private String db;

    public Map<String, Object> compute() throws Exception {
        Map<String, Object> result = new HashMap<>();

        try (Connection c = DriverManager.getConnection(db);
             Statement s = c.createStatement()) {

            // total messages
            ResultSet totalRs = s.executeQuery("SELECT COUNT(*) FROM messages");
            int total = totalRs.next() ? totalRs.getInt(1) : 0;

            // messages per sender (top 10)
            ResultSet senderRs = s.executeQuery(
                    "SELECT from_msisdn, COUNT(*) AS cnt " +
                            "FROM messages " +
                            "GROUP BY from_msisdn " +
                            "ORDER BY cnt DESC " +
                            "LIMIT 10"
            );

            List<Map<String, Object>> perSender = new ArrayList<>();
            while (senderRs.next()) {
                Map<String, Object> row = new HashMap<>();
                row.put("from", senderRs.getString("from_msisdn"));
                row.put("count", senderRs.getInt("cnt"));
                perSender.add(row);
            }

            // first & last timestamps
            ResultSet firstRs = s.executeQuery("SELECT MIN(ts) FROM messages");
            String firstTs = firstRs.next() ? firstRs.getString(1) : null;

            ResultSet lastRs = s.executeQuery("SELECT MAX(ts) FROM messages");
            String lastTs = lastRs.next() ? lastRs.getString(1) : null;

            result.put("total_messages", total);
            result.put("senders_count", perSender.size());
            result.put("messages_per_sender", perSender);
            result.put("first_message_ts", firstTs);
            result.put("last_message_ts", lastTs);
        }

        return result;
    }
}
