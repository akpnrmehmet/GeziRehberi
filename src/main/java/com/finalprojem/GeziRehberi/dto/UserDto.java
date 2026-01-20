package com.finalprojem.GeziRehberi.dto;

public class UserDto {
    private String username;
    private String password;
    private String email; // YENİ EKLENDİ

    // Getter - Setter
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getEmail() { return email; } // YENİ
    public void setEmail(String email) { this.email = email; } // YENİ
}