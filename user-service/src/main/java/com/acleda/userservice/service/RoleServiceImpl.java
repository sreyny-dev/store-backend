package com.acleda.userservice.service;

import com.acleda.userservice.dto.RoleRequest;
import com.acleda.userservice.model.Role;
import com.acleda.userservice.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService{

    private final RoleRepository roleRepository;

    @Override
    public void createRole(RoleRequest roleRequest) {
        Role role = new Role();
        role.setName(roleRequest.name());
        roleRepository.save(role);
    }
}
