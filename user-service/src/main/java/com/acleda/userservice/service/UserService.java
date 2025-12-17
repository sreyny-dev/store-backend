package com.acleda.userservice.service;

import com.acleda.userservice.dto.UserRequest;
import com.acleda.userservice.dto.UserResponse;
import org.springframework.stereotype.Service;

@Service
public interface UserService {
    void createUser(UserRequest userRequest);
    UserResponse findUserByEmpId(String employeeId);
}

