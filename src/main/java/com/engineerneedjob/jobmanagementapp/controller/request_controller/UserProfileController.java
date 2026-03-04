package com.engineerneedjob.jobmanagementapp.controller.request_controller;

import com.engineerneedjob.jobmanagementapp.model.UserProfile;
import com.engineerneedjob.jobmanagementapp.service.UserProfileService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/profile/user")
public class UserProfileController {

    private final UserProfileService userProfileService;

    public UserProfileController(UserProfileService userProfileService) {
        this.userProfileService = userProfileService;
    }

    @GetMapping
    public ResponseEntity<UserProfile> getCurrentUser()
    {
        String email = getCurrentEmail();
        UserProfile userProfile = userProfileService.getCurrentUserProfile(email);
        return new ResponseEntity<>(userProfile, HttpStatus.FOUND);
    }

    @PostMapping
    public ResponseEntity<UserProfile> saveUser(@RequestBody UserProfile userProfile)
    {
        String email = getCurrentEmail();
        return  new ResponseEntity<>(userProfileService.saveUserProfile(email, userProfile), HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<UserProfile> updateUser(@RequestBody UserProfile userProfile)
    {
        String email = getCurrentEmail();
        return  new ResponseEntity<>(userProfileService.updateUserProfile(email, userProfile), HttpStatus.CREATED);
    }

    @DeleteMapping
    public ResponseEntity<?> deleteUser()
    {
        String email = getCurrentEmail();
        userProfileService.deleteUserProfile(email);
        return ResponseEntity.noContent().build();
    }

    public String getCurrentEmail()
    {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if(authentication == null ||  !authentication.isAuthenticated())
        {
            throw new UsernameNotFoundException("Not authenticated");
        }
        return authentication.getName();
    }

}
