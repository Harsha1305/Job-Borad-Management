package com.engineerneedjob.jobmanagementapp.service.serviceImpl;

import com.engineerneedjob.jobmanagementapp.dao.UserEntityRepo;
import com.engineerneedjob.jobmanagementapp.model.Users;
import com.engineerneedjob.jobmanagementapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    private final UserEntityRepo userEntityRepo;
    private final PasswordEncoder passwordEncoder; //injected, not manually created

    //Constructor injection — Spring injects the same BCrypt bean from SecurityConfig
    public UserServiceImpl(UserEntityRepo userEntityRepo, PasswordEncoder passwordEncoder) {
        this.userEntityRepo = userEntityRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Users getCurrentUser(String email) {
        if (email == null || email.isBlank()) {
            throw new UsernameNotFoundException("Email cannot be empty");
        }
        // Use Optional instead of null check
        Users aInUser = userEntityRepo.findUserByEmail(email);
        if(aInUser == null){
            throw new UsernameNotFoundException("Email not found");
        }
        return aInUser;
    }

    @Override
    public Users saveUser(Users user) {
        // Uses the injected encoder — same instance SecurityConfig uses
        user.setPasswordHash(passwordEncoder.encode(user.getPasswordHash()));
        return userEntityRepo.save(user); // save()
    }

    @Override
    public Users updateUser(Users user) {
        Users existing = getCurrentUser(user.getEmail());

        //Only update safe fields — never overwrite password or roles here
        if (user.getFullName() != null) existing.setFullName(user.getFullName());
        if (user.getAvatarUrl() != null) existing.setAvatarUrl(user.getAvatarUrl());

        return userEntityRepo.save(existing);
    }

    @Override
    public boolean deleteUser(String userName) {
        Users existing = getCurrentUser(userName); // throws if not found
        existing.setActive(false); //soft delete — just deactivate
        userEntityRepo.save(existing);
        return true;
    }
}
