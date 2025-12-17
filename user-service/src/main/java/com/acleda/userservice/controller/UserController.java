package com.acleda.userservice.controller;

import com.acleda.userservice.dto.UserRequest;
import com.acleda.userservice.dto.UserResponse;
import com.acleda.userservice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user")
public class UserController {
    private final UserService userService;


    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/create")
    void createUser(@RequestBody UserRequest userRequest){
        userService.createUser(userRequest);
    }

    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/find-by-employee-id/{employeeId}")
    UserResponse findUserByEmpId(@PathVariable String employeeId){
        System.out.println("Hello controller");
        return userService.findUserByEmpId(employeeId);
    }

}

