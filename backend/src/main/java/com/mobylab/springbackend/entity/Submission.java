package com.mobylab.springbackend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "submissions", schema = "project")
public class Submission {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", referencedColumnName = "id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "quiz_id", referencedColumnName = "id", nullable = false)
    private Quiz quiz;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id", referencedColumnName = "id", nullable = false)
    private Question question;

    @Column(name = "selected_answer", nullable = false)
    private Integer selectedAnswer; // 1-4 indicating which answer was selected

    @Column(name = "is_correct")
    private Boolean isCorrect;

    @Column(name = "submitted_at", nullable = false)
    private LocalDateTime submittedAt;

    public UUID getId() {
        return id;
    }

    public Submission setId(UUID id) {
        this.id = id;
        return this;
    }

    public User getUser() {
        return user;
    }

    public Submission setUser(User user) {
        this.user = user;
        return this;
    }

    public Quiz getQuiz() {
        return quiz;
    }

    public Submission setQuiz(Quiz quiz) {
        this.quiz = quiz;
        return this;
    }

    public Question getQuestion() {
        return question;
    }

    public Submission setQuestion(Question question) {
        this.question = question;
        return this;
    }

    public Integer getSelectedAnswer() {
        return selectedAnswer;
    }

    public Submission setSelectedAnswer(Integer selectedAnswer) {
        if (selectedAnswer < 1 || selectedAnswer > 4) {
            throw new IllegalArgumentException("Selected answer must be between 1 and 4");
        }
        this.selectedAnswer = selectedAnswer;
        return this;
    }

    public Boolean getIsCorrect() {
        return isCorrect;
    }

    public Submission setIsCorrect(Boolean isCorrect) {
        this.isCorrect = isCorrect;
        return this;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }

    public Submission setSubmittedAt(LocalDateTime submittedAt) {
        this.submittedAt = submittedAt;
        return this;
    }

    // Helper method to check if the answer is correct
    public void checkAnswer() {
        if (question != null && selectedAnswer != null) {
            this.isCorrect = selectedAnswer.equals(question.getCorrectAnswer());
        }
    }

    // Helper method to get the text of the selected answer
    public String getSelectedAnswerText() {
        if (question == null || selectedAnswer == null) {
            return null;
        }
        return switch (selectedAnswer) {
            case 1 -> question.getAnswer1();
            case 2 -> question.getAnswer2();
            case 3 -> question.getAnswer3();
            case 4 -> question.getAnswer4();
            default -> throw new IllegalStateException("Invalid selected answer number: " + selectedAnswer);
        };
    }
} 