package com.mobylab.springbackend.dto.subject;

import java.util.Set;
import java.util.UUID;

public class SubjectResponseDTO {
    private UUID id;
    private String name;
    private Set<UUID> quizIds;
    private Set<UUID> enrolledUserIds;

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

    public Set<UUID> getQuizIds() {
        return quizIds;
    }

    public void setQuizIds(Set<UUID> quizIds) {
        this.quizIds = quizIds;
    }

    public Set<UUID> getEnrolledUserIds() {
        return enrolledUserIds;
    }

    public void setEnrolledUserIds(Set<UUID> enrolledUserIds) {
        this.enrolledUserIds = enrolledUserIds;
    }
} 