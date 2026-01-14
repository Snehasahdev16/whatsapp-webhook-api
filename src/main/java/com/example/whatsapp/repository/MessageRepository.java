package com.example.whatsapp.repository;

import com.example.whatsapp.dto.MessageDto;
import com.example.whatsapp.dto.WebhookRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Repository
public class MessageRepository {

    @Value("${DATABASE_URL}")
    private String db;

    public boolean insert(WebhookRequest r) throws Exception {
        try (Connection c = DriverManager.getConnection(db);
             PreparedStatement ps = c.prepareStatement(
                     "INSERT INTO messages " +
                             "(message_id, from_msisdn, to_msisdn, ts, text, created_at) " +
                             "VALUES (?, ?, ?, ?, ?, ?)"
             )) {

            ps.setString(1, r.message_id);
            ps.setString(2, r.from);
            ps.setString(3, r.to);
            ps.setString(4, r.ts);
            ps.setString(5, r.text);
            ps.setString(6, Instant.now().toString());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            return false; // duplicate or constraint violation
        }
    }

    public List<MessageDto> list(
            String from, String since, String q,
            int limit, int offset, int[] total
    ) throws Exception {

        StringBuilder where = new StringBuilder(" WHERE 1=1 ");
        List<Object> args = new ArrayList<>();

        if (from != null) {
            where.append("AND from_msisdn = ? ");
            args.add(from);
        }
        if (since != null) {
            where.append("AND ts >= ? ");
            args.add(since);
        }
        if (q != null) {
            where.append("AND LOWER(text) LIKE ? ");
            args.add("%" + q.toLowerCase() + "%");
        }

        try (Connection c = DriverManager.getConnection(db)) {

            // total count
            try (PreparedStatement cnt = c.prepareStatement(
                    "SELECT COUNT(*) FROM messages" + where
            )) {
                for (int i = 0; i < args.size(); i++) {
                    cnt.setObject(i + 1, args.get(i));
                }
                total[0] = cnt.executeQuery().getInt(1);
            }

            // paginated query
            try (PreparedStatement ps = c.prepareStatement(
                    "SELECT * FROM messages" + where +
                            " ORDER BY ts ASC, message_id ASC LIMIT ? OFFSET ?"
            )) {

                int i = 1;
                for (Object a : args) {
                    ps.setObject(i++, a);
                }
                ps.setInt(i++, limit);
                ps.setInt(i, offset);

                ResultSet rs = ps.executeQuery();
                List<MessageDto> list = new ArrayList<>();

                while (rs.next()) {
                    list.add(new MessageDto(
                            rs.getString("message_id"),
                            rs.getString("from_msisdn"),
                            rs.getString("to_msisdn"),
                            rs.getString("ts"),
                            rs.getString("text")
                    ));
                }
                return list;
            }
        }
    }
}
