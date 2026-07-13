package com.priyanka.urlshortener.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import com.priyanka.urlshortener.dto.UrlDetailsResponse;
import com.priyanka.urlshortener.dto.UrlRequest;
import com.priyanka.urlshortener.dto.UrlResponse;
import com.priyanka.urlshortener.dto.UrlStatsResponse;
import com.priyanka.urlshortener.service.QrCodeService;
import com.priyanka.urlshortener.service.UrlService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/url")
@SecurityRequirement(name = "bearerAuth")
public class UrlController {

    private final UrlService urlService;
    private final QrCodeService qrCodeService;


    public UrlController(
            UrlService urlService,
            QrCodeService qrCodeService) {

        this.urlService = urlService;
        this.qrCodeService = qrCodeService;

    }



    @PostMapping("/shorten")
    public UrlResponse shorten(

            @AuthenticationPrincipal UserDetails userDetails,

            @Valid @RequestBody UrlRequest request

    ) {


        String email = userDetails.getUsername();


        return urlService.shortenUrl(

                request.getOriginalUrl(),
                request.getExpiryDays(),
                request.getCustomCode(),
                email

        );

    }




    @GetMapping("/stats/{shortCode}")
    public UrlStatsResponse getStats(
            @PathVariable String shortCode) {

        return urlService.getStats(shortCode);

    }



    @GetMapping(value = "/qr/{shortCode}",
            produces = MediaType.IMAGE_PNG_VALUE)

    public ResponseEntity<byte[]> getQRCode(
            @PathVariable String shortCode)
            throws Exception {


        String url =
                "http://localhost:8080/" + shortCode;


        byte[] image =
                qrCodeService.generateQRCode(url);


        return ResponseEntity.ok(image);

    }




    @DeleteMapping("/delete/{shortCode}")
    public ResponseEntity<String> deleteUrl(

            @PathVariable String shortCode,

            @AuthenticationPrincipal UserDetails userDetails

    ) {


        urlService.deleteUrl(
                shortCode,
                userDetails.getUsername()
        );


        return ResponseEntity.ok(
                "Short URL deleted successfully."
        );

    }





    @GetMapping("/all")
    public Page<UrlDetailsResponse> getAllUrls(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "5") int size

    ) {


        return urlService.getAllUrls(page,size);

    }




    @GetMapping("/search")
    public List<UrlDetailsResponse> searchUrls(

            @RequestParam String keyword

    ) {


        return urlService.searchUrls(keyword);

    }

}