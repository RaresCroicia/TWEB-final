package com.mobylab.springbackend.dto.quiz;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.UUID;

public class QuizRequestDTO {
    @NotBlank(message = "Quiz name is required")
    @Size(min = 3, max = 100, message = "Quiz name must be between 3 and 100 characters")
    private String name;

    @NotNull(message = "Subject ID is required")
    private UUID subjectId;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public UUID getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(UUID subjectId) {
        this.subjectId = subjectId;
    }
} 