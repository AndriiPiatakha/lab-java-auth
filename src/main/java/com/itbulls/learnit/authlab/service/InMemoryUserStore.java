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
        return Optional.ofNullable(byEmail.get(email));
    }

    public User saveNew(String email, String passwordHash, String displayName) {
        long id = seq.incrementAndGet();
        User u = new User(id, email, passwordHash, displayName);
        byId.put(id, u);
        byEmail.put(email, u);
        return u;
    }

    public Optional<User> findById(long id) {
        return Optional.ofNullable(byId.get(id));
    }
}
