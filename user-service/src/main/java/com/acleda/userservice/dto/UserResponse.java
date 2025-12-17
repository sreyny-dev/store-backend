package com.acleda.userservice.dto;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record UserResponse(
        String employeeId,
        String firstName,
        String lastName,
        String gender,
        String email,
        String phoneNumber,
        String password,
        String position,
        String branch,
        Boolean accountStatus,
        LocalDateTime createdAt
) {
}