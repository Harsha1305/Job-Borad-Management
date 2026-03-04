package com.engineerneedjob.jobmanagementapp.model;

import com.engineerneedjob.jobmanagementapp.model.enums.EmploymentType;
import com.engineerneedjob.jobmanagementapp.model.enums.ExperienceLevel;
import com.engineerneedjob.jobmanagementapp.model.enums.JobStatus;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.Set;

@Document(collection = "job_posts")
@Data @NoArgsConstructor
public class JobPost extends AuditedEntity {

    @Id
    private ObjectId id;
    @Indexed
    private ObjectId employerId;

    private String title;

    @Indexed(unique = true)
    private String slug;

    private String description;
    private String requirements;
    private String responsibilities;
    private String location;

    private Boolean remote = false;
    private Boolean hybrid = false;

    private EmploymentType employmentType;
    private ExperienceLevel experienceLevel;

    private Integer salaryMin;
    private Integer salaryMax;

    private BigDecimal equityMin;
    private BigDecimal equityMax;

    private String currency = "USD";

    @Indexed
    private JobStatus status = JobStatus.DRAFT;

    private Boolean featured = false;
    private Boolean urgent = false;

    private String applyUrl;

    private OffsetDateTime  closesAt;
    private OffsetDateTime  publishedAt;

    private Set<ObjectId> tagIds = new HashSet<>(); // store tag ids (or embed tags, but ids scale better)
}
