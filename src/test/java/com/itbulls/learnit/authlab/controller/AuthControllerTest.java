package com.itbulls.learnit.authlab.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.itbulls.learnit.authlab.dto.LoginRequest;
import com.itbulls.learnit.authlab.dto.RegisterRequest;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Run with the Lab "Test" button. No server/ports required.
 */
public class AuthControllerTest {

    private MockMvc mvc;
    private final ObjectMapper mapper = new ObjectMapper();

    @BeforeEach
    void setup() {
        mvc = MockMvcBuilders.standaloneSetup(new AuthController()).build();
    }

    @Test
    void register_login_profile_happy_path() throws Exception {
        // Register
        RegisterRequest reg = new RegisterRequest("user@example.com", "secret123", "User One");
        String regPayload = mapper.writeValueAsString(reg);

        String location = mvc.perform(post("/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(regPayload))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", containsString("/users/")))
                .andExpect(jsonPath("$.email").value("user@example.com"))
                .andExpect(jsonPath("$.displayName").value("User One"))
                .andReturn().getResponse().getHeader("Location");

        // Login
        LoginRequest login = new LoginRequest("user@example.com", "secret123");
        String loginPayload = mapper.writeValueAsString(login);

        String token = mvc.perform(post("/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loginPayload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token", not(isEmptyOrNullString())))
                .andReturn()
                .getResponse()
                .getContentAsString();

        String tokenValue = mapper.readTree(token).get("token").asText();

        // Profile
        mvc.perform(get("/profile").header("Authorization", "Bearer " + tokenValue))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("user@example.com"))
                .andExpect(jsonPath("$.displayName").value("User One"));
    }

    @Test
    void duplicate_email_returns_conflict() throws Exception {
        RegisterRequest reg = new RegisterRequest("dupe@example.com", "secret123", "Dupe");
        String payload = mapper.writeValueAsString(reg);

        mvc.perform(post("/register").contentType(MediaType.APPLICATION_JSON).content(payload))
                .andExpect(status().isCreated());

        mvc.perform(post("/register").contentType(MediaType.APPLICATION_JSON).content(payload))
                .andExpect(status().isConflict());
    }

    @Test
    void wrong_password_returns_unauthorized() throws Exception {
        RegisterRequest reg = new RegisterRequest("x@example.com", "secret123", "X");
        String payload = mapper.writeValueAsString(reg);

        mvc.perform(post("/register").contentType(MediaType.APPLICATION_JSON).content(payload))
                .andExpect(status().isCreated());

        LoginRequest bad = new LoginRequest("x@example.com", "nope");
        mvc.perform(post("/login").contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(bad)))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void profile_without_token_returns_unauthorized() throws Exception {
        mvc.perform(get("/profile"))
                .andExpect(status().isUnauthorized());
    }
}
