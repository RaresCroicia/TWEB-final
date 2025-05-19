package com.mobylab.springbackend.controller;

import com.mobylab.springbackend.dto.question.QuestionRequestDTO;
import com.mobylab.springbackend.dto.question.QuestionResponseDTO;
import com.mobylab.springbackend.service.QuestionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/questions")
@CrossOrigin(origins = "*")
public class QuestionController {
    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<QuestionResponseDTO> createQuestion(@Valid @RequestBody QuestionRequestDTO questionRequestDTO) {
        return new ResponseEntity<>(questionService.createQuestion(questionRequestDTO), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<QuestionResponseDTO> getQuestionById(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(questionService.getQuestionById(id));
    }

    @GetMapping
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<List<QuestionResponseDTO>> getAllQuestions() {
        return ResponseEntity.ok(questionService.getAllQuestions());
    }

    @GetMapping("/quiz/{quizId}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<List<QuestionResponseDTO>> getQuestionsByQuizId(@PathVariable("quizId") UUID quizId) {
        return ResponseEntity.ok(questionService.getQuestionsByQuizId(quizId));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<QuestionResponseDTO> updateQuestion(
            @PathVariable("id") UUID id,
            @Valid @RequestBody QuestionRequestDTO questionRequestDTO) {
        return ResponseEntity.ok(questionService.updateQuestion(id, questionRequestDTO));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteQuestion(@PathVariable("id") UUID id) {
        questionService.deleteQuestion(id);
        return ResponseEntity.noContent().build();
    }
} 