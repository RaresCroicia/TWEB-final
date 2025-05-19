package com.mobylab.springbackend.dto.user;

import java.util.Set;
import java.util.UUID;

public class UserResponseDTO {
    private UUID id;
    private String username;
    private String email;
    private UUID roleId;
    private Set<UUID> enrolledSubjectIds;

    public UUID getId() {
        return id;
    }

    public UserResponseDTO setId(UUID id) {
        this.id = id;
        return this;
    }

    public String getUsername() {
        return username;
    }

    public UserResponseDTO setUsername(String username) {
        this.username = username;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public UserResponseDTO setEmail(String email) {
        this.email = email;
        return this;
    }

    public UUID getRoleId() {
        return roleId;
    }

    public UserResponseDTO setRoleId(UUID roleId) {
        this.roleId = roleId;
        return this;
    }

    public Set<UUID> getEnrolledSubjectIds() {
        return enrolledSubjectIds;
    }

    public UserResponseDTO setEnrolledSubjectIds(Set<UUID> enrolledSubjectIds) {
        this.enrolledSubjectIds = enrolledSubjectIds;
        return this;
    }
} 