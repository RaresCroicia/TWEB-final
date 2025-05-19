package com.mobylab.springbackend.controller;

import com.mobylab.springbackend.dto.submission.SubmissionRequestDTO;
import com.mobylab.springbackend.dto.submission.SubmissionResponseDTO;
import com.mobylab.springbackend.service.SubmissionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/submissions")
@CrossOrigin(origins = "*")
public class SubmissionController {
    private final SubmissionService submissionService;

    public SubmissionController(SubmissionService submissionService) {
        this.submissionService = submissionService;
    }

    @PostMapping("/user/{userId}")
    public ResponseEntity<SubmissionResponseDTO> createSubmission(
            @PathVariable("userId") UUID userId,
            @Valid @RequestBody SubmissionRequestDTO submissionRequestDTO) {
        return new ResponseEntity<>(submissionService.createSubmission(userId, submissionRequestDTO), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SubmissionResponseDTO> getSubmissionById(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(submissionService.getSubmissionById(id));
    }

    @GetMapping
    public ResponseEntity<List<SubmissionResponseDTO>> getAllSubmissions() {
        return ResponseEntity.ok(submissionService.getAllSubmissions());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<SubmissionResponseDTO>> getSubmissionsByUserId(@PathVariable("userId") UUID userId) {
        return ResponseEntity.ok(submissionService.getSubmissionsByUserId(userId));
    }

    @GetMapping("/quiz/{quizId}")
    public ResponseEntity<List<SubmissionResponseDTO>> getSubmissionsByQuizId(@PathVariable("quizId") UUID quizId) {
        return ResponseEntity.ok(submissionService.getSubmissionsByQuizId(quizId));
    }

    @GetMapping("/question/{questionId}")
    public ResponseEntity<List<SubmissionResponseDTO>> getSubmissionsByQuestionId(@PathVariable("questionId") UUID questionId) {
        return ResponseEntity.ok(submissionService.getSubmissionsByQuestionId(questionId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSubmission(@PathVariable("id") UUID id) {
        submissionService.deleteSubmission(id);
        return ResponseEntity.noContent().build();
    }
} 