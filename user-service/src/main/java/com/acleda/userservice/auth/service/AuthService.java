package com.acleda.userservice.auth.service;

import com.acleda.userservice.auth.dto.JwtResponse;
import com.acleda.userservice.auth.dto.LoginRequest;
import com.acleda.userservice.auth.dto.RefreshTokenRequest;

public interface AuthService {

    JwtResponse login(LoginRequest loginRequest);
    JwtResponse refreshToken(RefreshTokenRequest refreshToken);

}