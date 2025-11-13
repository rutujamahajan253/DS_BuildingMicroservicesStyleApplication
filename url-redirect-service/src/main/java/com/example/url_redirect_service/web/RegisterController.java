package com.example.url_redirect_service.web;

import com.example.url_redirect_service.domain.RedirectLink;
import com.example.url_redirect_service.domain.RedirectLinkRepository;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal")
public class RegisterController {

    private final RedirectLinkRepository repo;

    public RegisterController(RedirectLinkRepository repo) {
        this.repo = repo;
    }

    public record RegisterRequest(
            @NotBlank String code,
            @NotBlank String longUrl
    ) {}

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        RedirectLink existing = repo.findByCode(req.code()).orElse(null);

        if (existing == null) {
            repo.save(new RedirectLink(req.code(), req.longUrl()));
        } else {
            existing.setLongUrl(req.longUrl());
            repo.save(existing);
        }

        return ResponseEntity.ok().build();
    }
}