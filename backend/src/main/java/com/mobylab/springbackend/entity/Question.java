package com.mobylab.springbackend.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "questions", schema = "project")
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    @Column(name = "question_text", nullable = false)
    private String questionText;

    @Column(name = "answer1", nullable = false)
    private String answer1;

    @Column(name = "answer2", nullable = false)
    private String answer2;

    @Column(name = "answer3", nullable = false)
    private String answer3;

    @Column(name = "answer4", nullable = false)
    private String answer4;

    @Column(name = "correct_answer", nullable = false)
    private Integer correctAnswer; // 1-4 indicating which answer is correct

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "quiz_id", referencedColumnName = "id")
    private Quiz quiz;

    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL)
    private Set<Submission> submissions = new HashSet<>();

    public UUID getId() {
        return id;
    }

    public Question setId(UUID id) {
        this.id = id;
        return this;
    }

    public String getQuestionText() {
        return questionText;
    }

    public Question setQuestionText(String questionText) {
        this.questionText = questionText;
        return this;
    }

    public String getAnswer1() {
        return answer1;
    }

    public Question setAnswer1(String answer1) {
        this.answer1 = answer1;
        return this;
    }

    public String getAnswer2() {
        return answer2;
    }

    public Question setAnswer2(String answer2) {
        this.answer2 = answer2;
        return this;
    }

    public String getAnswer3() {
        return answer3;
    }

    public Question setAnswer3(String answer3) {
        this.answer3 = answer3;
        return this;
    }

    public String getAnswer4() {
        return answer4;
    }

    public Question setAnswer4(String answer4) {
        this.answer4 = answer4;
        return this;
    }

    public Integer getCorrectAnswer() {
        return correctAnswer;
    }

    public Question setCorrectAnswer(Integer correctAnswer) {
        if (correctAnswer < 1 || correctAnswer > 4) {
            throw new IllegalArgumentException("Correct answer must be between 1 and 4");
        }
        this.correctAnswer = correctAnswer;
        return this;
    }

    public Quiz getQuiz() {
        return quiz;
    }

    public Question setQuiz(Quiz quiz) {
        this.quiz = quiz;
        return this;
    }

    public Set<Submission> getSubmissions() {
        return submissions;
    }

    public Question setSubmissions(Set<Submission> submissions) {
        this.submissions = submissions;
        return this;
    }

    // Helper methods for managing relationships
    public void addSubmission(Submission submission) {
        submissions.add(submission);
        submission.setQuestion(this);
    }

    public void removeSubmission(Submission submission) {
        submissions.remove(submission);
        submission.setQuestion(null);
    }

    // Helper method to get the correct answer text
    public String getCorrectAnswerText() {
        return switch (correctAnswer) {
            case 1 -> answer1;
            case 2 -> answer2;
            case 3 -> answer3;
            case 4 -> answer4;
            default -> throw new IllegalStateException("Invalid correct answer number: " + correctAnswer);
        };
    }
} 