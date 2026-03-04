package com.engineerneedjob.jobmanagementapp.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Map;

@Document(collection = "employers")
@Data @NoArgsConstructor
public class Employers extends AuditedEntity {

    @Id
    private ObjectId id;

    @Indexed(unique = true)
    private ObjectId userId;   // owner user

    private String companyName;

    @Indexed(unique = true)
    private String companySlug;

    private String logoUrl;
    private String website;
    private String industry;
    private String companySize;

    private String description;
    private String hqLocation;

    private Boolean verified = false;
    private String tier = "FREE";

    private Map<String, Object> metadata;
}