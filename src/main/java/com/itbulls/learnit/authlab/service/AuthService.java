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
        // TODO: if email exists -> return Optional.empty()
        // else create user with hashed password
        return Optional.empty();
    }

    public Optional<String> login(String email, String rawPassword) {
        // TODO: verify password; if OK, issue token; else empty
        return Optional.empty();
    }

    public Optional<User> profile(String token) {
        // TODO: resolve token to userId and return user
        return Optional.empty();
    }

    public void logout(String token) {
        // TODO: revoke token (optional)
    }
}
