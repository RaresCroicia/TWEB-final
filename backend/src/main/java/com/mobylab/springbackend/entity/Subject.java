package com.mobylab.springbackend.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "subjects", schema = "project")
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    @Column(name = "name", unique = true)
    private String name;

    @OneToMany(mappedBy = "subject", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Quiz> quizzes = new HashSet<>();

    @ManyToMany(mappedBy = "enrolledSubjects")
    private Set<User> enrolledUsers = new HashSet<>();

    public UUID getId() {
        return id;
    }

    public Subject setId(UUID id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public Subject setName(String name) {
        this.name = name;
        return this;
    }

    public Set<Quiz> getQuizzes() {
        return quizzes;
    }

    public Subject setQuizzes(Set<Quiz> quizzes) {
        this.quizzes = quizzes;
        return this;
    }

    public Set<User> getEnrolledUsers() {
        return enrolledUsers;
    }

    public Subject setEnrolledUsers(Set<User> enrolledUsers) {
        this.enrolledUsers = enrolledUsers;
        return this;
    }

    // Helper methods for managing relationships
    public void addQuiz(Quiz quiz) {
        quizzes.add(quiz);
        quiz.setSubject(this);
    }

    public void removeQuiz(Quiz quiz) {
        quizzes.remove(quiz);
        quiz.setSubject(null);
    }

    public void addUser(User user) {
        enrolledUsers.add(user);
        user.getEnrolledSubjects().add(this);
    }

    public void removeUser(User user) {
        enrolledUsers.remove(user);
        user.getEnrolledSubjects().remove(this);
    }
} 