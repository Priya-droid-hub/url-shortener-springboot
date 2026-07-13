package com.priyanka.urlshortener.repository;

import com.priyanka.urlshortener.entity.UrlMapping;
import com.priyanka.urlshortener.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface UrlRepository extends JpaRepository<UrlMapping, Long> {


    Optional<UrlMapping> findByShortCode(String shortCode);


    Optional<UrlMapping> findByOriginalUrl(String originalUrl);


    List<UrlMapping> findByUser(User user);


    List<UrlMapping> findByUserEmail(String email);


    Optional<UrlMapping> findByShortCodeAndUser(
            String shortCode,
            User user
    );


    List<UrlMapping> findTop5ByUserOrderByCreatedAtDesc(
            User user
    );


    List<UrlMapping> findByOriginalUrlContainingIgnoreCaseOrShortCodeContainingIgnoreCase(
            String originalUrl,
            String shortCode
    );

}