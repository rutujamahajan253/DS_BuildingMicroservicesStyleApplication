package com.example.url_redirect_service.service;

import com.example.url_redirect_service.domain.RedirectLink;
import com.example.url_redirect_service.domain.RedirectLinkRepository;
import org.springframework.stereotype.Service;

@Service
public class RedirectLookupService {

    private final RedirectLinkRepository repo;

    public RedirectLookupService(RedirectLinkRepository repo) {
        this.repo = repo;
    }

    public String resolve(String code) {
        return repo.findByCode(code)
                .map(RedirectLink::getLongUrl)
                .orElse(null);
    }
}