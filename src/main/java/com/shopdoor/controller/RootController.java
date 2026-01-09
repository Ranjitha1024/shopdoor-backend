package com.shopdoor.controller;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class RootController {

    @GetMapping("/")
    public Map<String, String> health() {
        return Map.of(
                "status", "UP",
                "app", "Shopdoor",
                "version", "1.0.0"
        );
    }
}
