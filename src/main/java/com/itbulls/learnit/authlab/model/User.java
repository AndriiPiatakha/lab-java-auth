package com.itbulls.learnit.authlab.model;

/**
 * Simple user model. Password should be stored hashed.
 */
public class User {
    private long id;
    private String email;
    private String passwordHash; // never store raw passwords!
    private String displayName;

    public User() {}

    public User(long id, String email, String passwordHash, String displayName) {
        this.id = id;
        this.email = email;
        this.passwordHash = passwordHash;
        this.displayName = displayName;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public String getDisplayName() { return displayName; }
    public void setDisplayName(String displayName) { this.displayName = displayName; }
}
