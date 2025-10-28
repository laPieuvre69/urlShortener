package com.example.urlshortener.adapters.inbound.rest;

import com.example.urlshortener.application.UrlService;
import com.example.urlshortener.domain.model.UrlMapping;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/api/urls")
public class UrlController {
    private final UrlService service;
    public UrlController(UrlService service){this.service = service;}

    public static record CreateRequest(String longUrl){}
    public static record CreateResponse(String shortUrl, String shortCode){}

    @PostMapping
    public ResponseEntity<CreateResponse> create(@RequestBody CreateRequest req){
        if(req.longUrl() == null || req.longUrl().isBlank()){
            return ResponseEntity.badRequest().build();
        }
        UrlMapping mapping = service.createShortUrl(req.longUrl());
        String base = ServletUriComponentsBuilder.fromCurrentContextPath().build().toUriString();
        String shortUrl = base + "/" + mapping.getShortCode();
        return ResponseEntity.ok(new CreateResponse(shortUrl, mapping.getShortCode()));
    }
}
