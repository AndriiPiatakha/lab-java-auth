package com.itbulls.learnit.authlab.dto;

/**
 * Safe user DTO for responses (no password).
 */
public class UserResponse {
    private long id;
    private String email;
    private String displayName;

    public UserResponse() {}

    public UserResponse(long id, String email, String displayName) {
        this.id = id; this.email = email; this.displayName = displayName;
    }

    public long getId() { return id; }
    public String getEmail() { return email; }
    public String getDisplayName() { return displayName; }

    public void setId(long id) { this.id = id; }
    public void setEmail(String email) { this.email = email; }
    public void setDisplayName(String displayName) { this.displayName = displayName; }
}
