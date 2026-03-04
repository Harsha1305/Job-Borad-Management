package com.engineerneedjob.jobmanagementapp.service;

import com.engineerneedjob.jobmanagementapp.dao.UserEntityRepo;
import com.engineerneedjob.jobmanagementapp.model.Users;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Service // registers this as a Spring bean so SecurityConfig can inject it
public class UserDetailServiceImpl implements UserDetailsService {

    private final UserEntityRepo userRepository;

    public UserDetailServiceImpl(UserEntityRepo userRepository) {
        this.userRepository = userRepository;
    }

    // UserDetailsService is a Spring Security INTERFACE with one job:
    // "Given an email/username, go find that user and return a UserDetails object"
    // Spring Security calls this automatically during every authentication attempt
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        // STEP 1 — Hit MongoDB, find user by email
        // If not found → throw UsernameNotFoundException → Spring returns 401
        Users user = userRepository.findUsersByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));

        // STEP 2 — Convert your DB roles ["USER"] into Spring Security format [ROLE_USER]
        // SimpleGrantedAuthority is Spring's wrapper for permission strings
        List<GrantedAuthority> authorities = user.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role)) // USER → ROLE_USER
                .collect(Collectors.toList());

        System.out.println(">>> Authorities: " + authorities);


        // STEP 3 — Build a UserDetails object Spring Security understands
        // This is NOT your Users model — it's Spring's own user representation
        // Spring will then BCrypt-compare the incoming password against .password() value
        return User.withUsername(user.getEmail())
                .password(user.getPasswordHash())
                .authorities(authorities) // use authorities() not roles()
                .build();
    }
}
