package com.priyanka.urlshortener.service;


import com.priyanka.urlshortener.dto.DashboardResponse;
import com.priyanka.urlshortener.dto.UrlDetailsResponse;
import com.priyanka.urlshortener.dto.UrlResponse;
import com.priyanka.urlshortener.dto.UrlStatsResponse;

import com.priyanka.urlshortener.entity.UrlMapping;
import com.priyanka.urlshortener.entity.User;

import com.priyanka.urlshortener.repository.UrlRepository;
import com.priyanka.urlshortener.repository.UserRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

@Service
public class UrlService {


    private final UrlRepository repository;
    private final UserRepository userRepository;


    public UrlService(
            UrlRepository repository,
            UserRepository userRepository) {

        this.repository = repository;
        this.userRepository = userRepository;

    }



    // =========================
    // DELETE URL (SECURED)
    // =========================

    public void deleteUrl(
            String shortCode,
            String email) {


        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));


        UrlMapping url = repository
                .findByShortCodeAndUser(shortCode, user)
                .orElseThrow(() ->
                        new RuntimeException(
                                "URL not found or not owned by user"
                        ));


        repository.delete(url);

    }





    // =========================
    // SEARCH URL
    // =========================

    public List<UrlDetailsResponse> searchUrls(
            String keyword) {


        List<UrlMapping> urls =
                repository
                        .findByOriginalUrlContainingIgnoreCaseOrShortCodeContainingIgnoreCase(
                                keyword,
                                keyword
                        );


        return urls.stream()
                .map(url -> new UrlDetailsResponse(

                        url.getOriginalUrl(),
                        url.getShortCode(),
                        url.getClickCount(),
                        url.getCreatedAt(),
                        url.getExpiryDate()

                ))
                .collect(Collectors.toList());

    }





    // =========================
    // CREATE SHORT URL
    // =========================

    public UrlResponse shortenUrl(

            String originalUrl,

            Integer expiryDays,

            String customCode,

            String email

    ) {


        Optional<UrlMapping> existingUrl =
                repository.findByOriginalUrl(originalUrl);



        if(existingUrl.isPresent()) {

            return new UrlResponse(
                    "http://localhost:8080/"
                            + existingUrl.get().getShortCode()
            );

        }




        User user = userRepository.findByEmail(email)

                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"
                        ));





        String shortCode;




        if(customCode != null &&
                !customCode.isBlank()) {


            if(repository.findByShortCode(customCode)
                    .isPresent()) {


                throw new RuntimeException(
                        "Custom short code already exists."
                );

            }


            shortCode = customCode;


        }


        else {


            do {

                shortCode = generateCode();


            } while(repository
                    .findByShortCode(shortCode)
                    .isPresent());

        }





        UrlMapping url = new UrlMapping();


        url.setOriginalUrl(originalUrl);

        url.setShortCode(shortCode);

        url.setCreatedAt(
                LocalDateTime.now()
        );

        url.setExpiryDate(
                LocalDateTime.now()
                        .plusDays(expiryDays)
        );

        url.setClickCount(0L);

        url.setUser(user);



        repository.save(url);




        return new UrlResponse(

                "http://localhost:8080/"
                        + shortCode

        );

    }







    // =========================
    // REDIRECT
    // =========================

    public String getOriginalUrl(
            String shortCode) {


        UrlMapping url =
                repository.findByShortCode(shortCode)

                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Short URL not found"
                                ));



        if(url.getExpiryDate()
                .isBefore(LocalDateTime.now())) {


            throw new RuntimeException(
                    "This short URL has expired."
            );

        }



        if(url.getClickCount()==null) {

            url.setClickCount(0L);

        }



        url.setClickCount(
                url.getClickCount()+1
        );



        repository.save(url);



        return url.getOriginalUrl();

    }







    // =========================
    // STATS
    // =========================

    public UrlStatsResponse getStats(
            String shortCode) {


        UrlMapping url =
                repository.findByShortCode(shortCode)

                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Short URL not found"
                                ));



        return new UrlStatsResponse(

                url.getOriginalUrl(),

                url.getShortCode(),

                url.getClickCount(),

                url.getCreatedAt()

        );

    }







    // =========================
    // USER DASHBOARD
    // =========================

    // Dashboard - Get URLs of logged-in user

    public List<UrlDetailsResponse> getUserUrls(String email) {


        List<UrlMapping> urls =
                repository.findByUserEmail(email);



        return urls.stream()

                .map(url -> new UrlDetailsResponse(

                        url.getOriginalUrl(),
                        url.getShortCode(),
                        url.getClickCount(),
                        url.getCreatedAt(),
                        url.getExpiryDate()

                ))

                .collect(Collectors.toList());

    }
    // =========================
// USER DASHBOARD
// =========================

    public DashboardResponse getDashboard(String email) {


        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );


        List<UrlMapping> urls =
                repository.findByUser(user);


        long totalUrls = urls.size();


        long totalClicks = urls.stream()
                .mapToLong(url ->
                        url.getClickCount() == null ? 0 : url.getClickCount()
                )
                .sum();


        long activeUrls = urls.stream()
                .filter(url ->
                        url.getExpiryDate()
                                .isAfter(LocalDateTime.now())
                )
                .count();



        List<UrlDetailsResponse> recentUrls =
                repository.findTop5ByUserOrderByCreatedAtDesc(user)
                        .stream()
                        .map(url -> new UrlDetailsResponse(
                                url.getOriginalUrl(),
                                url.getShortCode(),
                                url.getClickCount(),
                                url.getCreatedAt(),
                                url.getExpiryDate()
                        ))
                        .toList();



        return new DashboardResponse(
                totalUrls,
                totalClicks,
                activeUrls,
                recentUrls
        );

    }


    // =========================
    // PAGINATION
    // =========================

    public Page<UrlDetailsResponse> getAllUrls(
            int page,
            int size) {


        return repository
                .findAll(PageRequest.of(page,size))

                .map(url -> new UrlDetailsResponse(

                        url.getOriginalUrl(),

                        url.getShortCode(),

                        url.getClickCount(),

                        url.getCreatedAt(),

                        url.getExpiryDate()

                ));

    }







    // =========================
    // GENERATE CODE
    // =========================

    private String generateCode() {


        String characters =
                "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";


        Random random = new Random();


        StringBuilder code =
                new StringBuilder();



        for(int i=0;i<6;i++) {


            code.append(
                    characters.charAt(
                            random.nextInt(
                                    characters.length()
                            )
                    )
            );

        }


        return code.toString();

    }

}