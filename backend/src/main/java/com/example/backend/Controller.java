package com.example.backend;

import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class Controller {

    private final CacheService cacheService;

    public Controller(CacheService cacheService) {
        this.cacheService = cacheService;
    }

    @PostMapping("/add")
    public Mono<Long> addData(@RequestBody Map<String,String> request) {
        return cacheService.addMessage(request.get("message"));
    }

    @PostMapping("/get")
    public Mono<List<String>> getData() {
        return cacheService.getMessages();
    }

    @PostMapping("/clear")
    public Mono<Void> clearData() {
        return cacheService.clearMessages();
    }
}
