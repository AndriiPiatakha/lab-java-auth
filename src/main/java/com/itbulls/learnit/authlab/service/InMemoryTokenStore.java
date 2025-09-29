package com.itbulls.learnit.authlab.service;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Token store mapping tokens -> userId.
 * Optional: you could add simple expiry, but not required for the lab.
 */
public class InMemoryTokenStore {

    private final Map<String, Long> tokenToUser = new ConcurrentHashMap<>();

    public String issueToken(long userId) {
        String token = UUID.randomUUID().toString();
        tokenToUser.put(token, userId);
        return token;
    }

    public Optional<Long> resolveUserId(String token) {
        return Optional.ofNullable(tokenToUser.get(token));
    }

    public void revoke(String token) {
        tokenToUser.remove(token);
    }
}
