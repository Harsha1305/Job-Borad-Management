package com.engineerneedjob.jobmanagementapp.dao;

import com.engineerneedjob.jobmanagementapp.model.Users;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserEntityRepo extends MongoRepository<Users, ObjectId> {
    Users findUserByEmail(String email);

    Optional<Users> findUsersByEmail(String email);

}
