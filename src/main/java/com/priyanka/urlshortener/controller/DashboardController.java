package com.priyanka.urlshortener.controller;


import com.priyanka.urlshortener.dto.DashboardResponse;
import com.priyanka.urlshortener.service.UrlService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {


    private final UrlService urlService;


    public DashboardController(UrlService urlService) {
        this.urlService = urlService;
    }



    @GetMapping
    public DashboardResponse dashboard(
            @AuthenticationPrincipal UserDetails userDetails
    ){

        return urlService.getDashboard(
                userDetails.getUsername()
        );
    }

}