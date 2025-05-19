package com.mobylab.springbackend.dto.submission;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public class SubmissionRequestDTO {
    @NotNull(message = "Question ID is required")
    private UUID questionId;

    @NotNull(message = "Quiz ID is required")
    private UUID quizId;

    @NotNull(message = "Selected answer is required")
    private Integer selectedAnswer;

    public UUID getQuestionId() {
        return questionId;
    }

    public void setQuestionId(UUID questionId) {
        this.questionId = questionId;
    }

    public UUID getQuizId() {
        return quizId;
    }

    public void setQuizId(UUID quizId) {
        this.quizId = quizId;
    }

    public Integer getSelectedAnswer() {
        return selectedAnswer;
    }

    public void setSelectedAnswer(Integer selectedAnswer) {
        this.selectedAnswer = selectedAnswer;
    }
} 