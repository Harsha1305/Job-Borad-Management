package com.engineerneedjob.jobmanagementapp.service;


import com.engineerneedjob.jobmanagementapp.model.UserProfile;
import org.bson.types.ObjectId;

public interface UserProfileService {

    UserProfile getCurrentUserProfile(String id);

    UserProfile saveUserProfile(String id, UserProfile userProfile);

    UserProfile updateUserProfile(String id, UserProfile userProfile);

    public boolean deleteUserProfile(String id);
}
