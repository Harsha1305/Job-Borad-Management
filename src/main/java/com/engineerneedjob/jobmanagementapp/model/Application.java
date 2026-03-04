package com.engineerneedjob.jobmanagementapp.model;

import com.engineerneedjob.jobmanagementapp.model.enums.ApplicationStatus;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.CompoundIndexes;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.OffsetDateTime;

@Document(collection = "applications")
@Data @NoArgsConstructor
@CompoundIndexes({
        @CompoundIndex(name = "uq_job_user", def = "{'jobId': 1, 'userId': 1}", unique = true),
        @CompoundIndex(name = "idx_job_status", def = "{'jobId': 1, 'status': 1}"),
        @CompoundIndex(name = "idx_user_status", def = "{'userId': 1, 'status': 1}")
})
public class Application extends AuditedEntity {

    @Id
    private ObjectId id;

    @Indexed
    private ObjectId jobId;

    @Indexed
    private ObjectId userId;

    private ApplicationStatus status = ApplicationStatus.SUBMITTED;

    private String coverLetter;
    private String resumeUrl;

    private String answers;       // consider Map<String,Object> if JSON-like

    private String source;
    private String employerNotes;

    private OffsetDateTime  submittedAt = OffsetDateTime .now();
    private OffsetDateTime  viewedAt;
    private OffsetDateTime  statusUpdatedAt;
}
