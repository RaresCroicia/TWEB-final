package com.mobylab.springbackend.controller;

import com.mobylab.springbackend.dto.SubjectEnrollmentRequestDTO;
import com.mobylab.springbackend.dto.subject.SubjectRequestDTO;
import com.mobylab.springbackend.dto.subject.SubjectResponseDTO;
import com.mobylab.springbackend.service.SubjectService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/subjects")
@CrossOrigin(origins = "*")
public class SubjectController {
    private final SubjectService subjectService;

    public SubjectController(SubjectService subjectService) {
        this.subjectService = subjectService;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SubjectResponseDTO> createSubject(@Valid @RequestBody SubjectRequestDTO subjectRequestDTO) {
        return new ResponseEntity<>(subjectService.createSubject(subjectRequestDTO), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<SubjectResponseDTO> getSubjectById(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(subjectService.getSubjectById(id));
    }

    @GetMapping
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<List<SubjectResponseDTO>> getAllSubjects() {
        return ResponseEntity.ok(subjectService.getAllSubjects());
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<List<SubjectResponseDTO>> getSubjectsByUserId(@PathVariable("userId") UUID userId) {
        return ResponseEntity.ok(subjectService.getSubjectsByUserId(userId));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SubjectResponseDTO> updateSubject(
            @PathVariable("id") UUID id,
            @Valid @RequestBody SubjectRequestDTO subjectRequestDTO) {
        return ResponseEntity.ok(subjectService.updateSubject(id, subjectRequestDTO));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteSubject(@PathVariable("id") UUID id) {
        subjectService.deleteSubject(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/enroll")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    @Operation(summary = "Enroll a user in a subject")
    public ResponseEntity<Void> enrollUserInSubject(
            @Valid @RequestBody SubjectEnrollmentRequestDTO request) {
        subjectService.enrollUserInSubject(request.getSubjectId(), request.getUserId());
        return ResponseEntity.ok().build();
    }

    @PostMapping("/unenroll")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    @Operation(summary = "Unenroll a user from a subject")
    public ResponseEntity<Void> unenrollUserFromSubject(
            @Valid @RequestBody SubjectEnrollmentRequestDTO request) {
        subjectService.unenrollUserFromSubject(request.getSubjectId(), request.getUserId());
        return ResponseEntity.ok().build();
    }
} 