package com.acleda.userservice.auth.controller;

import com.acleda.userservice.auth.dto.JwtResponse;
import com.acleda.userservice.auth.dto.LoginRequest;
import com.acleda.userservice.auth.dto.RefreshTokenRequest;
import com.acleda.userservice.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/login")
    JwtResponse login(@Valid @RequestBody LoginRequest loginRequest) {
        System.out.println("Login request received: " + loginRequest);
        return authService.login(loginRequest);
    }


    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/refresh-token")
    JwtResponse refreshToken(@Valid @RequestBody RefreshTokenRequest refreshTokenRequest) {
        return authService.refreshToken(refreshTokenRequest);
    }

}
