package com.example.whatsapp.controller;

import com.example.whatsapp.service.StatsService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class StatsController {

    private final StatsService service;

    public StatsController(StatsService service) {
        this.service = service;
    }

    @GetMapping("/stats")
    public Map<String, Object> stats() throws Exception {
        return service.compute();
    }
}

