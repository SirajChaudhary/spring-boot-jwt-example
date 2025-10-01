// Purpose: application user service and Spring Security UserDetailsService implementation
package com.example.service;

import com.example.entity.User;
import com.example.repository.UserRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class UserService implements UserDetailsService {
    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    // loads user and converts stored roles (comma-separated) into Spring roles
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User u = repo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
        String[] roles = u.getRoles().split(",");
        // User.builder().roles(...) expects role names without "ROLE_" prefix
        return org.springframework.security.core.userdetails.User.builder()
                .username(u.getUsername())
                .password(u.getPassword())
                .roles(roles)
                .build();
    }

    public User save(User user) {
        return repo.save(user);
    }
}
