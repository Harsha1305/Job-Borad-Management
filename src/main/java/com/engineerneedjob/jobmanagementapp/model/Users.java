package com.engineerneedjob.jobmanagementapp.model;

import com.engineerneedjob.jobmanagementapp.model.enums.Roles;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "users")
@Data @NoArgsConstructor
public class Users extends AuditedEntity {

    @Id
    private ObjectId id;

    @Indexed(unique = true)
    private String email;

    private String passwordHash;

    private List<Roles> roles = new ArrayList<>();;

    private String fullName;
    private String avatarUrl;

    private Boolean verified = false;
    private Boolean active = true;

    private Instant lastLoginAt;
}
