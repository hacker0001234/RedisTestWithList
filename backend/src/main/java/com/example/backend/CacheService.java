package com.example.backend;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class CacheService {

    private final ReactiveRedisTemplate<String, String> redisTemplate;
    private static final int MAX_MESSAGES = 10;

    public CacheService(@Qualifier("reactiveRedisTemplate") ReactiveRedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public Mono<Long> addMessage(String message) {
        String key = "chat:messages";
        return redisTemplate.opsForList()
                .leftPush(key, message)
                .flatMap(size -> redisTemplate.opsForList()
                        .trim(key, 0, MAX_MESSAGES - 1)
                        .thenReturn(size));
    }

    public Mono<List<String>> getMessages() {
        String key = "chat:messages";
        return redisTemplate.opsForList().range(key, 0, MAX_MESSAGES - 1)
                .collectList();
    }

    public Mono<Void> clearMessages() {
        String key = "chat:messages";
        return redisTemplate.delete(key).then();
    }
}
