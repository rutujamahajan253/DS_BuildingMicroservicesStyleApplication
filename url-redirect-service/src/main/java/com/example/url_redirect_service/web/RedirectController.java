package com.example.url_redirect_service.web;

import com.example.url_redirect_service.service.RedirectLookupService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@Controller
public class RedirectController {

    private final RedirectLookupService service;

    public RedirectController(RedirectLookupService service) {
        this.service = service;
    }

    @GetMapping("/r/{code}")
    public ResponseEntity<?> redirect(@PathVariable String code) {
        String longUrl = service.resolve(code);
        if (longUrl == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(302)
                .location(URI.create(longUrl))
                .build();
    }
}