package com.engineerneedjob.jobmanagementapp.service.serviceImpl;

import com.engineerneedjob.jobmanagementapp.dao.UserProfileRepo;
import com.engineerneedjob.jobmanagementapp.model.UserProfile;
import com.engineerneedjob.jobmanagementapp.model.Users;
import com.engineerneedjob.jobmanagementapp.service.UserProfileService;
import com.engineerneedjob.jobmanagementapp.service.UserService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserProfileServiceImpl implements UserProfileService {

    private final UserProfileRepo userProfileRepo;
    private final UserService userService;

    public UserProfileServiceImpl(UserProfileRepo userProfileRepo, UserService userService) {
        this.userProfileRepo = userProfileRepo;
        this.userService = userService;
    }

    @Override
    public UserProfile getCurrentUserProfile(String email) {
        Users user = userService.getCurrentUser(email); // ✅ first get the user
        return userProfileRepo.findByUser(user)         // ✅ then find profile by user ref
                .orElseThrow(() -> new RuntimeException("Profile not found for: " + email));

    }

    @Override
    public UserProfile saveUserProfile(String email, UserProfile userProfile) {
        Users user = userService.getCurrentUser(email);

        if (userProfileRepo.findByUser(user).isPresent()) {
            throw new RuntimeException("Profile already exists for: " + email);
        }

        userProfile.setUser(user);
        return userProfileRepo.save(userProfile);
    }

    @Override
    public UserProfile updateUserProfile(String email, UserProfile updatedProfile) {
        Users user = userService.getCurrentUser(email);

        UserProfile existing = userProfileRepo.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Profile not found for: " + email));

        System.out.println(">>> existing id before save: " + existing.getId());

        if (updatedProfile.getHeadline() != null)     existing.setHeadline(updatedProfile.getHeadline());
        if (updatedProfile.getBio() != null)          existing.setBio(updatedProfile.getBio());
        if (updatedProfile.getLocation() != null)     existing.setLocation(updatedProfile.getLocation());
        if (updatedProfile.getRemoteOpen() != null)   existing.setRemoteOpen(updatedProfile.getRemoteOpen());
        if (updatedProfile.getYearsExp() != null)     existing.setYearsExp(updatedProfile.getYearsExp());
        if (updatedProfile.getSkills() != null)       existing.setSkills(updatedProfile.getSkills());
        if (updatedProfile.getResumeUrl() != null)    existing.setResumeUrl(updatedProfile.getResumeUrl());
        if (updatedProfile.getLinkedinUrl() != null)  existing.setLinkedinUrl(updatedProfile.getLinkedinUrl());
        if (updatedProfile.getGithubUrl() != null)    existing.setGithubUrl(updatedProfile.getGithubUrl());
        if (updatedProfile.getPortfolioUrl() != null) existing.setPortfolioUrl(updatedProfile.getPortfolioUrl());
        if (updatedProfile.getSalaryMin() != null)    existing.setSalaryMin(updatedProfile.getSalaryMin());
        if (updatedProfile.getSalaryMax() != null)    existing.setSalaryMax(updatedProfile.getSalaryMax());
        if (updatedProfile.getMetadata() != null)     existing.setMetadata(updatedProfile.getMetadata());

        return userProfileRepo.save(existing);
    }

    @Override
    public boolean deleteUserProfile(String email) {
        Users user = userService.getCurrentUser(email);
        UserProfile existing = userProfileRepo.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Profile not found for: " + email));
        userProfileRepo.delete(existing);
        return true;
    }
}
