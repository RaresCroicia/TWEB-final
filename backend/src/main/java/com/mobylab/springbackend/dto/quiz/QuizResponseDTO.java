package com.mobylab.springbackend.dto.quiz;

import java.util.Set;
import java.util.UUID;

public class QuizResponseDTO {
    private UUID id;
    private String name;
    private UUID subjectId;
    private Set<UUID> questionIds;
    private Set<UUID> submissionIds;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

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

    public Set<UUID> getQuestionIds() {
        return questionIds;
    }

    public void setQuestionIds(Set<UUID> questionIds) {
        this.questionIds = questionIds;
    }

    public Set<UUID> getSubmissionIds() {
        return submissionIds;
    }

    public void setSubmissionIds(Set<UUID> submissionIds) {
        this.submissionIds = submissionIds;
    }
} 