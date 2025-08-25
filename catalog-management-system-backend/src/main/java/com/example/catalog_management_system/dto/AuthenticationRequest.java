package com.example.catalog_management_system.dto;

import lombok.Data;

@Data
public class AuthenticationRequest {
    private String username;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    private String password;
}
// Data Transfer Object (DTO) for user authentication requests, containing username and password fields.
