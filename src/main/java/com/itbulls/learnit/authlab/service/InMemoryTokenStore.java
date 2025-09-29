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
        // TODO: generate a random token and store mapping
        return null;
    }

    public Optional<Long> resolveUserId(String token) {
        // TODO: return userId for the given token
        return Optional.empty();
    }

    public void revoke(String token) {
        // TODO: remove token mapping
    }
}
