package com.example.catalog_management_system.services.auth;

import com.example.catalog_management_system.dto.SignupRequest;
import com.example.catalog_management_system.dto.UserDto;

public interface AuthService {
    UserDto createUser(SignupRequest signupRequest);

    Boolean hasUserWithEmail(String email);
}
