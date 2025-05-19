package com.mobylab.springbackend.controller;

import com.mobylab.springbackend.dto.quiz.QuizRequestDTO;
import com.mobylab.springbackend.dto.quiz.QuizResponseDTO;
import com.mobylab.springbackend.service.QuizService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/quizzes")
@CrossOrigin(origins = "*")
public class QuizController {
    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    @PostMapping
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<QuizResponseDTO> createQuiz(@Valid @RequestBody QuizRequestDTO quizRequestDTO) {
        return new ResponseEntity<>(quizService.createQuiz(quizRequestDTO), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<QuizResponseDTO> getQuizById(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(quizService.getQuizById(id));
    }

    @GetMapping
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<List<QuizResponseDTO>> getAllQuizzes() {
        return ResponseEntity.ok(quizService.getAllQuizzes());
    }

    @GetMapping("/subject/{subjectId}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<List<QuizResponseDTO>> getQuizzesBySubjectId(@PathVariable("subjectId") UUID subjectId) {
        return ResponseEntity.ok(quizService.getQuizzesBySubjectId(subjectId));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<QuizResponseDTO> updateQuiz(
            @PathVariable("id") UUID id,
            @Valid @RequestBody QuizRequestDTO quizRequestDTO) {
        return ResponseEntity.ok(quizService.updateQuiz(id, quizRequestDTO));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteQuiz(@PathVariable("id") UUID id) {
        quizService.deleteQuiz(id);
        return ResponseEntity.noContent().build();
    }
} 