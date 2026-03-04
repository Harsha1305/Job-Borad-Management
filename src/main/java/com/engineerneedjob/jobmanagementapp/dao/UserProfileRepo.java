package com.engineerneedjob.jobmanagementapp.dao;

import com.engineerneedjob.jobmanagementapp.model.UserProfile;
import com.engineerneedjob.jobmanagementapp.model.Users;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserProfileRepo extends MongoRepository<UserProfile, String> {
    Optional<UserProfile> findById(ObjectId id);

    Optional<UserProfile> findByUser(Users user);
}
