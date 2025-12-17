package com.acleda.userservice.security;

import com.acleda.userservice.model.User;
import com.acleda.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {
    private final UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("Request User: "+ username);
        User user = userRepository
                .findByEmail(username)
                .orElseThrow(()->new UsernameNotFoundException(username));
        System.out.println("User from db email:" + user.getEmail());
        System.out.println("User from db pw:" + user.getPassword());
        CustomUserDetails customUserDetails= new CustomUserDetails();
        customUserDetails.setUser(user);
        return customUserDetails;
    }
}
