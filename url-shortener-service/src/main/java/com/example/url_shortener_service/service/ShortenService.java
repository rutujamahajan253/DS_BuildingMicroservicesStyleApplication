package com.example.url_shortener_service.service;

import com.example.url_shortener_service.domain.Link;
import com.example.url_shortener_service.domain.LinkRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
public class ShortenService {

    private final LinkRepository repo;
    private final CodeGenerator codeGenerator;
    private final RedirectClient redirectClient;

    public ShortenService(LinkRepository repo,
                          CodeGenerator codeGenerator,
                          RedirectClient redirectClient) {
        this.repo = repo;
        this.codeGenerator = codeGenerator;
        this.redirectClient = redirectClient;
    }

    @Transactional
    public Link shorten(String longUrl, String customCode) {
        String code;

        if (StringUtils.hasText(customCode)) {
            if (repo.existsByCode(customCode)) {
                throw new IllegalArgumentException("Code already taken");
            }
            code = customCode;
        } else {
            code = nextAvailableCode();
        }

        Link link = new Link(code, longUrl);
        link = repo.save(link);

        redirectClient.register(code, longUrl);

        return link;
    }

    private String nextAvailableCode() {
        String code;
        do {
            code = codeGenerator.generate(7);
        } while (repo.existsByCode(code));
        return code;
    }
}