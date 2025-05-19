package com.mobylab.springbackend.service;

import com.mobylab.springbackend.dto.quiz.QuizRequestDTO;
import com.mobylab.springbackend.dto.quiz.QuizResponseDTO;
import com.mobylab.springbackend.entity.Quiz;
import com.mobylab.springbackend.entity.Subject;
import com.mobylab.springbackend.exception.ResourceNotFoundException;
import com.mobylab.springbackend.repository.QuizRepository;
import com.mobylab.springbackend.repository.SubjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class QuizService {
    private final QuizRepository quizRepository;
    private final SubjectRepository subjectRepository;

    public QuizService(QuizRepository quizRepository, SubjectRepository subjectRepository) {
        this.quizRepository = quizRepository;
        this.subjectRepository = subjectRepository;
    }

    public QuizResponseDTO createQuiz(QuizRequestDTO quizRequestDTO) {
        Subject subject = subjectRepository.findById(quizRequestDTO.getSubjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Subject", "id", quizRequestDTO.getSubjectId()));

        if (quizRepository.existsByNameAndSubjectId(quizRequestDTO.getName(), quizRequestDTO.getSubjectId())) {
            throw new IllegalArgumentException("Quiz name already exists in this subject");
        }

        Quiz quiz = new Quiz()
                .setName(quizRequestDTO.getName())
                .setSubject(subject);

        Quiz savedQuiz = quizRepository.save(quiz);
        return convertToResponseDTO(savedQuiz);
    }

    public QuizResponseDTO getQuizById(UUID id) {
        Quiz quiz = quizRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Quiz", "id", id));
        return convertToResponseDTO(quiz);
    }

    public List<QuizResponseDTO> getAllQuizzes() {
        return quizRepository.findAll().stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    public List<QuizResponseDTO> getQuizzesBySubjectId(UUID subjectId) {
        return quizRepository.findAllBySubjectId(subjectId).stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    public QuizResponseDTO updateQuiz(UUID id, QuizRequestDTO quizRequestDTO) {
        Quiz quiz = quizRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Quiz", "id", id));

        Subject subject = subjectRepository.findById(quizRequestDTO.getSubjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Subject", "id", quizRequestDTO.getSubjectId()));

        if (!quiz.getName().equals(quizRequestDTO.getName()) && 
            quizRepository.existsByNameAndSubjectId(quizRequestDTO.getName(), quizRequestDTO.getSubjectId())) {
            throw new IllegalArgumentException("Quiz name already exists in this subject");
        }

        quiz.setName(quizRequestDTO.getName())
            .setSubject(subject);

        Quiz updatedQuiz = quizRepository.save(quiz);
        return convertToResponseDTO(updatedQuiz);
    }

    public void deleteQuiz(UUID id) {
        if (!quizRepository.existsById(id)) {
            throw new ResourceNotFoundException("Quiz", "id", id);
        }
        quizRepository.deleteById(id);
    }

    private QuizResponseDTO convertToResponseDTO(Quiz quiz) {
        QuizResponseDTO dto = new QuizResponseDTO();
        dto.setId(quiz.getId());
        dto.setName(quiz.getName());
        dto.setSubjectId(quiz.getSubject().getId());
        dto.setQuestionIds(quiz.getQuestions().stream()
                .map(question -> question.getId())
                .collect(Collectors.toSet()));
        dto.setSubmissionIds(quiz.getSubmissions().stream()
                .map(submission -> submission.getId())
                .collect(Collectors.toSet()));
        return dto;
    }
} 