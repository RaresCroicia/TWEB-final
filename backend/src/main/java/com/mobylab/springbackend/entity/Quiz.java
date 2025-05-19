package com.mobylab.springbackend.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "quizzes", schema = "project")
public class Quiz {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    @Column(name = "name")
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subject_id", referencedColumnName = "id")
    private Subject subject;

    @OneToMany(mappedBy = "quiz", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Question> questions = new HashSet<>();

    @OneToMany(mappedBy = "quiz", cascade = CascadeType.ALL)
    private Set<Submission> submissions = new HashSet<>();

    public UUID getId() {
        return id;
    }

    public Quiz setId(UUID id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public Quiz setName(String name) {
        this.name = name;
        return this;
    }

    public Subject getSubject() {
        return subject;
    }

    public Quiz setSubject(Subject subject) {
        this.subject = subject;
        return this;
    }

    public Set<Question> getQuestions() {
        return questions;
    }

    public Quiz setQuestions(Set<Question> questions) {
        this.questions = questions;
        return this;
    }

    public Set<Submission> getSubmissions() {
        return submissions;
    }

    public Quiz setSubmissions(Set<Submission> submissions) {
        this.submissions = submissions;
        return this;
    }

    // Helper methods for managing relationships
    public void addQuestion(Question question) {
        questions.add(question);
        question.setQuiz(this);
    }

    public void removeQuestion(Question question) {
        questions.remove(question);
        question.setQuiz(null);
    }

    public void addSubmission(Submission submission) {
        submissions.add(submission);
        submission.setQuiz(this);
    }

    public void removeSubmission(Submission submission) {
        submissions.remove(submission);
        submission.setQuiz(null);
    }
} 