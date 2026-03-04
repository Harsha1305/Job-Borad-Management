package com.engineerneedjob.jobmanagementapp.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.annotation.Version;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.security.core.userdetails.User;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

@Document(collection = "user_profile")
@Data
@NoArgsConstructor
public class UserProfile {
    @Id
    private String id;

    @DBRef
    private Users user;
    private String headline;
    private String bio;
    private String location;

    private Boolean remoteOpen = Boolean.TRUE;
    private Integer yearsExp;

    private Set<String> skills = new HashSet<>();

    private String resumeUrl;
    private String linkedinUrl;
    private String githubUrl;
    private String portfolioUrl;

    private Integer salaryMin;
    private Integer salaryMax;

    private String metadata;

    @CreatedDate                                // auto-populated by Spring Data
    private Instant createdAt;

    @LastModifiedDate                           // auto-updated on every save
    private Instant updatedAt;
}
