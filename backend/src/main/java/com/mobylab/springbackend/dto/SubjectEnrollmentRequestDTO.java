package com.mobylab.springbackend.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

@Schema(description = "Request for enrolling/unenrolling a user in a subject")
public class SubjectEnrollmentRequestDTO {
    
    @NotNull(message = "Subject ID is required")
    @Schema(description = "ID of the subject", example = "123e4567-e89b-12d3-a456-426614174000")
    private UUID subjectId;
    
    @NotNull(message = "User ID is required")
    @Schema(description = "ID of the user", example = "123e4567-e89b-12d3-a456-426614174001")
    private UUID userId;

    public UUID getSubjectId() {
        return subjectId;
    }

    public UUID getUserId() {
        return userId;
    }
}