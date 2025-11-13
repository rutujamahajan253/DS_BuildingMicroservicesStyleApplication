package com.example.url_shortener_service.web;

import com.example.url_shortener_service.domain.Link;
import com.example.url_shortener_service.service.ShortenService;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.URL;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ShortenController {

    private final ShortenService service;

    public ShortenController(ShortenService service) {
        this.service = service;
    }

    public record ShortenRequest(
            @NotBlank @URL String longUrl,
            String customCode
    ) {}

    public record ShortenResponse(
            String longUrl,
            String code
    ) {}

    @PostMapping("/shorten")
    public ResponseEntity<ShortenResponse> shorten(@RequestBody ShortenRequest request) {
        Link link = service.shorten(request.longUrl(), request.customCode());
        return ResponseEntity.ok(new ShortenResponse(link.getLongUrl(), link.getCode()));
    }
}