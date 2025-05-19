package com.mobylab.springbackend.service;

import com.mobylab.springbackend.dto.submission.SubmissionRequestDTO;
import com.mobylab.springbackend.dto.submission.SubmissionResponseDTO;
import com.mobylab.springbackend.entity.Question;
import com.mobylab.springbackend.entity.Quiz;
import com.mobylab.springbackend.entity.Submission;
import com.mobylab.springbackend.entity.User;
import com.mobylab.springbackend.exception.ResourceNotFoundException;
import com.mobylab.springbackend.repository.QuestionRepository;
import com.mobylab.springbackend.repository.QuizRepository;
import com.mobylab.springbackend.repository.SubmissionRepository;
import com.mobylab.springbackend.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class SubmissionService {
    private final SubmissionRepository submissionRepository;
    private final UserRepository userRepository;
    private final QuizRepository quizRepository;
    private final QuestionRepository questionRepository;

    public SubmissionService(
            SubmissionRepository submissionRepository,
            UserRepository userRepository,
            QuizRepository quizRepository,
            QuestionRepository questionRepository) {
        this.submissionRepository = submissionRepository;
        this.userRepository = userRepository;
        this.quizRepository = quizRepository;
        this.questionRepository = questionRepository;
    }

    public SubmissionResponseDTO createSubmission(UUID userId, SubmissionRequestDTO submissionRequestDTO) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));
        Quiz quiz = quizRepository.findById(submissionRequestDTO.getQuizId())
                .orElseThrow(() -> new ResourceNotFoundException("Quiz", "id", submissionRequestDTO.getQuizId()));
        Question question = questionRepository.findById(submissionRequestDTO.getQuestionId())
                .orElseThrow(() -> new ResourceNotFoundException("Question", "id", submissionRequestDTO.getQuestionId()));

        if (submissionRequestDTO.getSelectedAnswer() < 1 || submissionRequestDTO.getSelectedAnswer() > 4) {
            throw new IllegalArgumentException("Selected answer must be between 1 and 4");
        }

        boolean isCorrect = submissionRequestDTO.getSelectedAnswer().equals(question.getCorrectAnswer());

        Submission submission = new Submission()
                .setUser(user)
                .setQuiz(quiz)
                .setQuestion(question)
                .setSelectedAnswer(submissionRequestDTO.getSelectedAnswer())
                .setIsCorrect(isCorrect)
                .setSubmittedAt(LocalDateTime.now());

        Submission savedSubmission = submissionRepository.save(submission);
        return convertToResponseDTO(savedSubmission);
    }

    public SubmissionResponseDTO getSubmissionById(UUID id) {
        Submission submission = submissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Submission", "id", id));
        return convertToResponseDTO(submission);
    }

    public List<SubmissionResponseDTO> getAllSubmissions() {
        return submissionRepository.findAll().stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    public List<SubmissionResponseDTO> getSubmissionsByUserId(UUID userId) {
        return submissionRepository.findAllByUserId(userId).stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    public List<SubmissionResponseDTO> getSubmissionsByQuizId(UUID quizId) {
        return submissionRepository.findAllByQuizId(quizId).stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    public List<SubmissionResponseDTO> getSubmissionsByQuestionId(UUID questionId) {
        return submissionRepository.findAllByQuestionId(questionId).stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    public void deleteSubmission(UUID id) {
        if (!submissionRepository.existsById(id)) {
            throw new ResourceNotFoundException("Submission", "id", id);
        }
        submissionRepository.deleteById(id);
    }

    private SubmissionResponseDTO convertToResponseDTO(Submission submission) {
        SubmissionResponseDTO dto = new SubmissionResponseDTO();
        dto.setId(submission.getId());
        dto.setUserId(submission.getUser().getId());
        dto.setQuizId(submission.getQuiz().getId());
        dto.setQuestionId(submission.getQuestion().getId());
        dto.setSelectedAnswer(submission.getSelectedAnswer());
        dto.setIsCorrect(submission.getIsCorrect());
        dto.setSubmittedAt(submission.getSubmittedAt());
        return dto;
    }
} 