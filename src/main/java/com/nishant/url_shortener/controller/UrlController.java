package com.nishant.url_shortener.controller;

import com.nishant.url_shortener.entity.Url;
import com.nishant.url_shortener.service.UrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class UrlController {

    @Autowired
    private UrlService urlService;

    @PostMapping("/shorten")
    public ResponseEntity<Map<String, String>> shortenUrl(@RequestBody Map<String, String> request) {
        String originalUrl = request.get("url");

        if (originalUrl == null || originalUrl.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "URL is required"));
        }

        Url url = urlService.shortenUrl(originalUrl);

        Map<String, String> response = new HashMap<>();
        response.put("originalUrl", url.getOriginalUrl());
        response.put("shortCode", url.getShortCode());
        response.put("shortUrl", "http://localhost:8080/" + url.getShortCode());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/stats/{shortCode}")
    public ResponseEntity<Map<String, Object>> getStats(@PathVariable String shortCode) {
        Url url = urlService.getStats(shortCode);

        Map<String, Object> response = new HashMap<>();
        response.put("originalUrl", url.getOriginalUrl());
        response.put("shortCode", url.getShortCode());
        response.put("clickCount", url.getClickCount());
        response.put("createdAt", url.getCreatedAt());

        return ResponseEntity.ok(response);
    }
}
