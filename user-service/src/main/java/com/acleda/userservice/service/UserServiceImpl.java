package com.acleda.userservice.service;

import com.acleda.userservice.constant.Gender;
import com.acleda.userservice.dto.UserRequest;
import com.acleda.userservice.dto.UserResponse;
import com.acleda.userservice.model.Role;
import com.acleda.userservice.model.User;
import com.acleda.userservice.repository.RoleRepository;
import com.acleda.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void createUser(UserRequest userRequest) {
        User user = new User();
        user.setUUID(UUID.randomUUID().toString());
        user.setEmployeeId(userRequest.employeeId());
        user.setFirstName(userRequest.firstName());
        user.setLastName(userRequest.lastName());

        String genderStr = userRequest.gender().toLowerCase();
        if (genderStr.equals("male")) {
            user.setGender(String.valueOf(Gender.MALE));
        } else if (genderStr.equals("female")) {
            user.setGender(String.valueOf(Gender.FEMALE));
        } else {
            throw new IllegalArgumentException("Invalid gender: " + userRequest.gender());
        }

        user.setEmail(userRequest.email());
        user.setPhoneNumber(userRequest.phoneNumber());
        user.setPassword(passwordEncoder.encode(userRequest.password()));
        user.setBranch(userRequest.branch());
        user.setPosition(userRequest.position());
        user.setAccountStatus(true);
        user.setCreatedAt(LocalDateTime.now());

        ArrayList<Role> roles = new ArrayList<>();
        roles.add(roleRepository.findById(1).orElseThrow());
        roles.add(roleRepository.findById(userRequest.roleId())
                        .orElseThrow());
        user.setRoles(roles);

        userRepository.save(user);

    }

    @Override
    public UserResponse findUserByEmpId(String employeeId) {
        System.out.println("Hellooooo service");
        User user=userRepository.findByEmployeeId(employeeId)
                .orElseThrow();
        System.out.println(user.getEmployeeId());
        UserResponse userResponse = UserResponse.builder()
                .employeeId(user.getEmployeeId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .gender(user.getGender())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .position(user.getPosition())
                .branch(user.getBranch())
                .accountStatus(user.getAccountStatus())
                .createdAt(user.getCreatedAt())
                .build();
        return userResponse;
    }
}
