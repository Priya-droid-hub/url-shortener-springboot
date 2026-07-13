
package com.priyanka.urlshortener.dto;

import java.time.LocalDateTime;

public class UrlDetailsResponse {

    private String originalUrl;
    private String shortCode;
    private Long clickCount;
    private LocalDateTime createdAt;
    private LocalDateTime expiryDate;

    public UrlDetailsResponse(String originalUrl,
                              String shortCode,
                              Long clickCount,
                              LocalDateTime createdAt,
                              LocalDateTime expiryDate) {

        this.originalUrl = originalUrl;
        this.shortCode = shortCode;
        this.clickCount = clickCount;
        this.createdAt = createdAt;
        this.expiryDate = expiryDate;
    }

    public String getOriginalUrl() {
        return originalUrl;
    }

    public String getShortCode() {
        return shortCode;
    }

    public Long getClickCount() {
        return clickCount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getExpiryDate() {
        return expiryDate;
    }
}