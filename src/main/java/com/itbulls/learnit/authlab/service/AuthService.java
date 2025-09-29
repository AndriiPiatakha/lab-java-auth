package com.itbulls.learnit.authlab.service;


import java.util.Optional;

import com.itbulls.learnit.authlab.model.User;

/**
 * Orchestrates registration, login, and profile lookup.
 */
public class AuthService {

    private final InMemoryUserStore users;
    private final InMemoryTokenStore tokens;
    private final PasswordHasher hasher;

    public AuthService(InMemoryUserStore users, InMemoryTokenStore tokens, PasswordHasher hasher) {
        this.users = users; this.tokens = tokens; this.hasher = hasher;
    }

    public Optional<User> register(String email, String rawPassword, String displayName) {
        if (users.findByEmail(email).isPresent()) return Optional.empty();
        String hash = hasher.hash(rawPassword);
        return Optional.of(users.saveNew(email, hash, displayName));
    }

    public Optional<String> login(String email, String rawPassword) {
        return users.findByEmail(email)
                .filter(u -> u.getPasswordHash().equals(hasher.hash(rawPassword)))
                .map(u -> tokens.issueToken(u.getId()));
    }

    public Optional<User> profile(String token) {
        return tokens.resolveUserId(token).flatMap(users::findById);
    }

    public void logout(String token) {
        tokens.revoke(token);
    }
}
