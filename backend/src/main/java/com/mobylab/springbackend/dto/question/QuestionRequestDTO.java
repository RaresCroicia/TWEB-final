package com.mobylab.springbackend.dto.question;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.UUID;

public class QuestionRequestDTO {
    @NotBlank(message = "Question text is required")
    @Size(min = 3, max = 500, message = "Question text must be between 3 and 500 characters")
    private String questionText;

    @NotBlank(message = "Answer 1 is required")
    @Size(max = 200, message = "Answer 1 must not exceed 200 characters")
    private String answer1;

    @NotBlank(message = "Answer 2 is required")
    @Size(max = 200, message = "Answer 2 must not exceed 200 characters")
    private String answer2;

    @NotBlank(message = "Answer 3 is required")
    @Size(max = 200, message = "Answer 3 must not exceed 200 characters")
    private String answer3;

    @NotBlank(message = "Answer 4 is required")
    @Size(max = 200, message = "Answer 4 must not exceed 200 characters")
    private String answer4;

    @NotNull(message = "Correct answer is required")
    private Integer correctAnswer;

    @NotNull(message = "Quiz ID is required")
    private UUID quizId;

    public String getQuestionText() {
        return questionText;
    }

    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    public String getAnswer1() {
        return answer1;
    }

    public void setAnswer1(String answer1) {
        this.answer1 = answer1;
    }

    public String getAnswer2() {
        return answer2;
    }

    public void setAnswer2(String answer2) {
        this.answer2 = answer2;
    }

    public String getAnswer3() {
        return answer3;
    }

    public void setAnswer3(String answer3) {
        this.answer3 = answer3;
    }

    public String getAnswer4() {
        return answer4;
    }

    public void setAnswer4(String answer4) {
        this.answer4 = answer4;
    }

    public Integer getCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(Integer correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    public UUID getQuizId() {
        return quizId;
    }

    public void setQuizId(UUID quizId) {
        this.quizId = quizId;
    }
} 