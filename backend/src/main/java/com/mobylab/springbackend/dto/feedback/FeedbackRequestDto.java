package com.mobylab.springbackend.dto.feedback;

import org.springframework.stereotype.Component;

@Component
public class FeedbackRequestDto {
    private String message;

    public String getMessage() {
        return message;
    }

    public FeedbackRequestDto setMessage(String message) {
        this.message = message;
        return this;
    }
} 