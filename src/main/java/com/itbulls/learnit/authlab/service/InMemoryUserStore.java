package com.itbulls.learnit.authlab.service;


import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import com.itbulls.learnit.authlab.model.User;

/**
 * In-memory user repository for the lab.
 */
public class InMemoryUserStore {

    private final Map<Long, User> byId = new ConcurrentHashMap<>();
    private final Map<String, User> byEmail = new ConcurrentHashMap<>();
    private final AtomicLong seq = new AtomicLong(0);

    public Optional<User> findByEmail(String email) {
        // TODO: return user by email
        return Optional.empty();
    }

    public User saveNew(String email, String passwordHash, String displayName) {
        // TODO: create new user with unique id; store in both maps; return saved user
        return null;
    }
}
