package com.acleda.userservice.dto;

public record UserRequest(
        String employeeId,
        String firstName,
        String lastName,
        String gender,
        String email,
        String phoneNumber,
        String password,
        String position,
        String branch,
        Integer roleId
) {
}
