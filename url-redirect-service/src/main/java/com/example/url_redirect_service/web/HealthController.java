package com.example.url_redirect_service.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class HealthController {

    @GetMapping("/r/healthcheck")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("OK");
    }
}