package com.example.whatsapp.logging;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Component
public class RequestLoggingFilter extends OncePerRequestFilter {

    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    protected void doFilterInternal(HttpServletRequest req,
                                    HttpServletResponse res,
                                    FilterChain chain)
            throws ServletException, IOException {

        long start = System.currentTimeMillis();
        String requestId = UUID.randomUUID().toString();

        chain.doFilter(req, res);

        Map<String, Object> log = new HashMap<>();
        log.put("ts", Instant.now().toString());
        log.put("level", "INFO");
        log.put("request_id", requestId);
        log.put("method", req.getMethod());
        log.put("path", req.getRequestURI());
        log.put("status", res.getStatus());
        log.put("latency_ms", System.currentTimeMillis() - start);

        System.out.println(mapper.writeValueAsString(log));
    }
}


