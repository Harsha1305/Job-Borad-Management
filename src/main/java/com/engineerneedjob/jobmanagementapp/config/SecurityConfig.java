package com.engineerneedjob.jobmanagementapp.config;

import com.engineerneedjob.jobmanagementapp.service.UserDetailServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsPasswordService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration // tells Spring this class contains bean definitions
@EnableWebSecurity // activates Spring Security for the whole application
public class SecurityConfig {

    private final UserDetailServiceImpl userDetailsService;

    // Injects the custom user loader so Spring Security knows
    // how to find users the YOUR database (MongoDB)
    public SecurityConfig(UserDetailServiceImpl userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    // This is the GATEKEEPER — every HTTP request passes through here first
    // before reaching any controller
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                // tells Spring WHICH auth logic to use
                .authenticationProvider(authenticationProvider())
                .authorizeHttpRequests(auth -> auth
                        // anyone can register/login/register/
                        .requestMatchers("/api/v1/auth/**").permitAll()
                        // only ADMIN role
                        .requestMatchers("/api/v1/admin/**").hasRole("ADMIN")
                        // only EMPLOYER role
                        .requestMatchers("/api/v1/employer/**").hasRole("EMPLOYER")
                        // any logged-in user
                        .requestMatchers("/api/v1/profile/**").authenticated()
                        // everything else needs login
                        .anyRequest().authenticated()
                )
                // accepts Base64 encoded "email:password" header
                .httpBasic(Customizer.withDefaults())
                // disabled because REST APIs are stateless
                .csrf(AbstractHttpConfigurer::disable)
                .build();
    }

    // This is the BOUNCER — takes credentials from the request and validates them
    // It does three things in sequence:
    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        //  1. calls userDetailsService.loadUserByUsername() to fetch user from DB
        //  2. calls passwordEncoder.matches(rawPassword, encodedPassword) to verify
        //  3. if both pass → grants Authentication object to SecurityContext
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    // This is the COORDINATOR — AuthController calls this directly in /login
    // It delegates to DaoAuthenticationProvider above to do actual validation
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    // BCrypt is a one-way hashing algorithm
    // Used in TWO places:
    //   1. saveUser()  → encodes plain text before storing in MongoDB
    //   2. login       → re-encodes incoming password and compares with stored hash
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
