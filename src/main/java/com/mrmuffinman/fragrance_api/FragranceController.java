package com.mrmuffinman.fragrance_api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FragranceController {
    
    @GetMapping("/")
    public String hello() {
        return "<h1>Welcome to the Fragrance API!</h1>" +
               "<p>This is a simple API to manage fragrances.</p>" +
               "<p>Use the endpoints to explore and manage your fragrance collection.</p>";
    }
}
