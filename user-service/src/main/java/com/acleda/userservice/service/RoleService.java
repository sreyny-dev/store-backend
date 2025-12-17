package com.acleda.userservice.service;

import com.acleda.userservice.dto.RoleRequest;
import org.springframework.stereotype.Service;

@Service
public interface RoleService {
    void createRole(RoleRequest roleRequest);
}
