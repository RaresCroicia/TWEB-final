package com.mobylab.springbackend.service;

import com.mobylab.springbackend.dto.subject.SubjectRequestDTO;
import com.mobylab.springbackend.dto.subject.SubjectResponseDTO;
import com.mobylab.springbackend.entity.Subject;
import com.mobylab.springbackend.entity.User;
import com.mobylab.springbackend.exception.BadRequestException;
import com.mobylab.springbackend.exception.ResourceNotFoundException;
import com.mobylab.springbackend.repository.SubjectRepository;
import com.mobylab.springbackend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.access.AccessDeniedException;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class SubjectService {

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private UserRepository userRepository;

    public SubjectResponseDTO createSubject(SubjectRequestDTO subjectRequestDTO) {
        if (subjectRepository.existsByName(subjectRequestDTO.getName())) {
            throw new BadRequestException("Subject with this name already exists");
        }

        Subject subject = new Subject()
                .setName(subjectRequestDTO.getName());

        Subject savedSubject = subjectRepository.save(subject);
        return convertToResponseDTO(savedSubject);
    }

    public SubjectResponseDTO getSubjectById(UUID id) {
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with id: " + id));
        return convertToResponseDTO(subject);
    }

    public List<SubjectResponseDTO> getAllSubjects() {
        return subjectRepository.findAll().stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    public List<SubjectResponseDTO> getSubjectsByUserId(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
        return user.getEnrolledSubjects().stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    public SubjectResponseDTO updateSubject(UUID id, SubjectRequestDTO subjectRequestDTO) {
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with id: " + id));

        if (!subject.getName().equals(subjectRequestDTO.getName()) &&
                subjectRepository.existsByName(subjectRequestDTO.getName())) {
            throw new BadRequestException("Subject with this name already exists");
        }

        subject.setName(subjectRequestDTO.getName());
        Subject updatedSubject = subjectRepository.save(subject);
        return convertToResponseDTO(updatedSubject);
    }

    public void deleteSubject(UUID id) {
        if (!subjectRepository.existsById(id)) {
            throw new ResourceNotFoundException("Subject not found with id: " + id);
        }
        subjectRepository.deleteById(id);
    }

    public void enrollUserInSubject(UUID subjectId, UUID userId) {
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with id: " + subjectId));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        if (subject.getEnrolledUsers().contains(user)) {
            throw new BadRequestException("User is already enrolled in this subject");
        }

        subject.getEnrolledUsers().add(user);
        user.getEnrolledSubjects().add(subject);
        subjectRepository.save(subject);
        userRepository.save(user);
    }

    public void unenrollUserFromSubject(UUID subjectId, UUID userId) {
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with id: " + subjectId));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        if (!subject.getEnrolledUsers().contains(user)) {
            throw new BadRequestException("User is not enrolled in this subject");
        }

        subject.getEnrolledUsers().remove(user);
        user.getEnrolledSubjects().remove(subject);
        subjectRepository.save(subject);
        userRepository.save(user);
    }

    public boolean isUserEnrollingSelf(UUID userId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            return false;
        }

        String currentUserEmail = authentication.getName();
        User currentUser = userRepository.findByEmail(currentUserEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Current user not found"));
        
        return currentUser.getId().equals(userId);
    }

    private SubjectResponseDTO convertToResponseDTO(Subject subject) {
        SubjectResponseDTO dto = new SubjectResponseDTO();
        dto.setId(subject.getId());
        dto.setName(subject.getName());
        
        Set<UUID> quizIds = subject.getQuizzes().stream()
                .map(quiz -> quiz.getId())
                .collect(Collectors.toSet());
        dto.setQuizIds(quizIds);
        
        Set<UUID> userIds = subject.getEnrolledUsers().stream()
                .map(user -> user.getId())
                .collect(Collectors.toSet());
        dto.setEnrolledUserIds(userIds);
        
        return dto;
    }
} 