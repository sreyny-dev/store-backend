package com.acleda.userservice.controller;

import com.acleda.userservice.dto.RoleRequest;
import com.acleda.userservice.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/role")
public class RoleController {

    private final RoleService roleService;

    @PreAuthorize("hasRole('MANAGER')")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/create")
    void createRole(@RequestBody RoleRequest roleRequest){
        roleService.createRole(roleRequest);
    }
}
