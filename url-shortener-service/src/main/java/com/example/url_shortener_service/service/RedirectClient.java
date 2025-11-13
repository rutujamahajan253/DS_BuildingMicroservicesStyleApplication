package com.example.url_shortener_service.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
public class RedirectClient {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${redirect.baseUrl:http://localhost:8081}")
    private String redirectBaseUrl;

    public void register(String code, String longUrl) {
        String url = redirectBaseUrl + "/internal/register";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, String> body = Map.of(
                "code", code,
                "longUrl", longUrl
        );

        HttpEntity<Map<String, String>> request = new HttpEntity<>(body, headers);

        restTemplate.exchange(url, HttpMethod.POST, request, Void.class);
    }
}