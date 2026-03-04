package com.engineerneedjob.jobmanagementapp.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "tag")
@Data
@NoArgsConstructor
public class Tag {
    @Id
    private ObjectId id;

    private String name;

    private String slug;

    private String category; // SKILL | TOOL | LANGUAGE | FRAMEWORK

}
