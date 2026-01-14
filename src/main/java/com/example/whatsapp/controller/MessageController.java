package com.example.whatsapp.controller;

import com.example.whatsapp.dto.MessageDto;
import com.example.whatsapp.repository.MessageRepository;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class MessageController {

    private final MessageRepository repo;

    public MessageController(MessageRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/messages")
    public Map<String, Object> list(
            @RequestParam(name = "limit", defaultValue = "50") int limit,
            @RequestParam(name = "offset", defaultValue = "0") int offset,
            @RequestParam(name = "from", required = false) String from,
            @RequestParam(name = "since", required = false) String since,
            @RequestParam(name = "q", required = false) String q
    ) throws Exception {

        limit = Math.min(100, Math.max(1, limit));
        offset = Math.max(0, offset);

        int[] total = new int[1];
        List<MessageDto> data =
                repo.list(from, since, q, limit, offset, total);

        Map<String, Object> response = new HashMap<>();
        response.put("data", data);
        response.put("total", total[0]);
        response.put("limit", limit);
        response.put("offset", offset);

        return response;
    }
}
