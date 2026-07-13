package com.priyanka.urlshortener.controller;


import com.priyanka.urlshortener.dto.UrlDetailsResponse;
import com.priyanka.urlshortener.service.UrlService;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/api/user")
public class UserController {


    private final UrlService urlService;


    public UserController(UrlService urlService) {

        this.urlService = urlService;

    }



    @GetMapping("/urls")
    public List<UrlDetailsResponse> getMyUrls(
            @AuthenticationPrincipal UserDetails userDetails
    ) {

        System.out.println("================================");
        System.out.println("Logged in user: " + userDetails.getUsername());
        System.out.println("================================");

        return urlService.getUserUrls(
                userDetails.getUsername()
        );
    }

}