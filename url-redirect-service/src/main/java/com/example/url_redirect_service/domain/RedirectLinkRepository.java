package com.example.url_redirect_service.domain;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RedirectLinkRepository extends JpaRepository<RedirectLink, Long> {
    Optional<RedirectLink> findByCode(String code);
}