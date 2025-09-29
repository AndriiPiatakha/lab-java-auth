package com.itbulls.learnit.authlab.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import com.itbulls.learnit.authlab.dto.LoginRequest;
import com.itbulls.learnit.authlab.dto.RegisterRequest;
import com.itbulls.learnit.authlab.dto.UserResponse;
import com.itbulls.learnit.authlab.model.User;
import com.itbulls.learnit.authlab.service.AuthService;
import com.itbulls.learnit.authlab.service.InMemoryTokenStore;
import com.itbulls.learnit.authlab.service.InMemoryUserStore;
import com.itbulls.learnit.authlab.service.PasswordHasher;
import java.util.Map;

import java.net.URI;

/**
 * REST API:
 *  POST /register
 *  POST /login
 *  GET  /profile  (Authorization: Bearer <token>)
 *  POST /logout   (optional)
 */
@RestController
@RequestMapping("/")
public class AuthController {

    private final InMemoryUserStore userStore = new InMemoryUserStore();
    private final InMemoryTokenStore tokenStore = new InMemoryTokenStore();
    private final PasswordHasher hasher = new PasswordHasher();
    private final AuthService auth = new AuthService(userStore, tokenStore, hasher);

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest req,
                                      UriComponentsBuilder uriBuilder) {
        return auth.register(req.getEmail(), req.getPassword(), req.getDisplayName())
                .map(u -> {
                    URI location = uriBuilder.path("/users/{id}").buildAndExpand(u.getId()).toUri();
                    return ResponseEntity.created(location).body(toResponse(u));
                })
                .orElseGet(() -> ResponseEntity.status(409).build()); // email already exists
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest req) {
        return auth.login(req.getEmail(), req.getPassword())
                .map(tok -> ResponseEntity.ok(Map.of("token", tok)))
                .orElseGet(() -> ResponseEntity.status(401).build());
    }

    @GetMapping("/profile")
    public ResponseEntity<?> profile(@RequestHeader(value = "Authorization", required = false) String authHeader) {
        String token = extractBearer(authHeader);
        if (token == null) return ResponseEntity.status(401).build();

        return auth.profile(token)
                .map(u -> ResponseEntity.ok(toResponse(u)))
                .orElseGet(() -> ResponseEntity.status(401).build());
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestHeader(value = "Authorization", required = false) String authHeader) {
        String token = extractBearer(authHeader);
        if (token != null) auth.logout(token);
        return ResponseEntity.noContent().build();
    }

    private static String extractBearer(String header) {
        if (header == null) return null;
        if (!header.startsWith("Bearer ")) return null;
        return header.substring("Bearer ".length()).trim();
    }

    private static UserResponse toResponse(User u) {
        return new UserResponse(u.getId(), u.getEmail(), u.getDisplayName());
    }
}