package com.example.urlshortener.controller;

import com.example.urlshortener.dto.UrlMappingDTO;
import com.example.urlshortener.service.UrlMappingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping("/tny")
@RequiredArgsConstructor
public class UrlMappingController {

    private final UrlMappingService urlMappingService;

    @GetMapping("/{shortKey}")
    public ResponseEntity<Void> redirectToLongUrl(@PathVariable String shortKey){
        Optional<String> optional = urlMappingService.getLongUrl(shortKey);
        return optional.<ResponseEntity<Void>>map(s -> ResponseEntity.status(HttpStatus.FOUND) // 302 redirect
                .location(URI.create(s))
                .build()).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public String createUrlMapping(@RequestBody UrlMappingDTO urlMappingDTO){
        return urlMappingService.insertUrlMapping(urlMappingDTO);
    }
}
