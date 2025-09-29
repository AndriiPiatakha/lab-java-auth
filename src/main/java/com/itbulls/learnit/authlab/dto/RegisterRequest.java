package com.itbulls.learnit.authlab.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Registration payload.
 */
public class RegisterRequest {
    @Email @NotBlank
    private String email;

    @NotBlank @Size(min = 6, message = "password must be at least 6 characters")
    private String password;

    @NotBlank
    private String displayName;

    public RegisterRequest() {}

    public RegisterRequest(String email, String password, String displayName) {
        this.email = email; this.password = password; this.displayName = displayName;
    }

    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getDisplayName() { return displayName; }

    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
    public void setDisplayName(String displayName) { this.displayName = displayName; }
}
