package com.mobylab.springbackend.controller;

import com.mobylab.springbackend.dto.feedback.FeedbackRequestDto;
import com.mobylab.springbackend.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    @PostMapping
    public ResponseEntity<Void> submitFeedback(@RequestBody FeedbackRequestDto feedbackRequestDto) {
        feedbackService.sendFeedback(feedbackRequestDto);
        return ResponseEntity.ok().build();
    }
} 