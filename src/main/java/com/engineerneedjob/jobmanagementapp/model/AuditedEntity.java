package com.engineerneedjob.jobmanagementapp.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.OffsetDateTime;


@Getter
@Setter
public abstract class AuditedEntity {

    @CreatedDate
    private OffsetDateTime  createdAt;

    @LastModifiedDate
    private OffsetDateTime  updatedAt;
}
