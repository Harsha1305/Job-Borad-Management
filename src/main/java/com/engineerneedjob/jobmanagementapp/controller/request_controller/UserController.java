package com.engineerneedjob.jobmanagementapp.controller.request_controller;

import com.engineerneedjob.jobmanagementapp.model.Users;
import com.engineerneedjob.jobmanagementapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/profile")
public class UserController {

    private final UserService userService;

    //Constructor injection instead of @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // GET "/profile" → get my UserProfile
    @GetMapping
    public ResponseEntity<Users> getCurrentUser() {
        String email = getCurrentEmail();
        Users user = userService.getCurrentUser(email);

        if (!user.getEmail().equals(email)) {
            throw new UsernameNotFoundException(email);
        }

        return ResponseEntity.ok(user);
    }

//    PUT "/profile" → update headline, bio, skills, salary range
    @PutMapping()
    public ResponseEntity<Users> updateUser(@RequestBody Users user) {
        return ResponseEntity.ok().build();
    }

//    DELETE "/account" → deactivate account (soft delete)
    @DeleteMapping()
    public ResponseEntity<Users> deleteUser(@RequestBody Users user) {
        return ResponseEntity.ok().build();
    }

    private String getCurrentEmail() {
        // if not authenticated, auth may be null or anonymous depending on config
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            throw new UsernameNotFoundException("Not authenticated");
        }
        return auth.getName();
    }
}
