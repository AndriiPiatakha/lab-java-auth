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

    // Wiring simple services manually to keep lab focused
    private final AuthService auth = new AuthService(
            new InMemoryUserStore(),
            new InMemoryTokenStore(),
            new PasswordHasher()
    );

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest req,
                                      UriComponentsBuilder uriBuilder) {
        // TODO:
        // - call auth.register(...)
        // - on success: 201 Created + Location /users/{id} + body UserResponse
        // - on conflict (email exists): 409 Conflict
        return ResponseEntity.status(501).build(); // NOT_IMPLEMENTED placeholder
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest req) {
        // TODO:
        // - call auth.login(...)
        // - on success: 200 OK + {"token":"..."}
        // - on failure: 401 Unauthorized
        return ResponseEntity.status(501).build();
    }

    @GetMapping("/profile")
    public ResponseEntity<?> profile(@RequestHeader(value = "Authorization", required = false) String authHeader) {
        // TODO:
        // - parse "Bearer <token>"
        // - call auth.profile(token)
        // - on success: 200 OK + UserResponse
        // - on failure/absent token: 401 Unauthorized
        return ResponseEntity.status(501).build();
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestHeader(value = "Authorization", required = false) String authHeader) {
        // Optional task
        // - revoke token if valid; respond 204 No Content even if token missing (idempotent)
        return ResponseEntity.status(501).build();
    }

    // Helper to map user model to safe response
    private static UserResponse toResponse(User u) {
        return new UserResponse(u.getId(), u.getEmail(), u.getDisplayName());
    }
}