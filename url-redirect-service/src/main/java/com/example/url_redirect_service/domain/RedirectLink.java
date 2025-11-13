package com.example.url_redirect_service.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "redirect_links")
public class RedirectLink {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 16)
    private String code;

    @Column(nullable = false, length = 2048)
    private String longUrl;

    public RedirectLink() {
    }

    public RedirectLink(String code, String longUrl) {
        this.code = code;
        this.longUrl = longUrl;
    }

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getLongUrl() {
        return longUrl;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setLongUrl(String longUrl) {
        this.longUrl = longUrl;
    }
}