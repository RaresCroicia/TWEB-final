package com.mobylab.springbackend.service;

import com.mobylab.springbackend.dto.question.QuestionRequestDTO;
import com.mobylab.springbackend.dto.question.QuestionResponseDTO;
import com.mobylab.springbackend.entity.Question;
import com.mobylab.springbackend.entity.Quiz;
import com.mobylab.springbackend.exception.ResourceNotFoundException;
import com.mobylab.springbackend.repository.QuestionRepository;
import com.mobylab.springbackend.repository.QuizRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class QuestionService {
    private final QuestionRepository questionRepository;
    private final QuizRepository quizRepository;

    public QuestionService(QuestionRepository questionRepository, QuizRepository quizRepository) {
        this.questionRepository = questionRepository;
        this.quizRepository = quizRepository;
    }

    public QuestionResponseDTO createQuestion(QuestionRequestDTO questionRequestDTO) {
        Quiz quiz = quizRepository.findById(questionRequestDTO.getQuizId())
                .orElseThrow(() -> new ResourceNotFoundException("Quiz", "id", questionRequestDTO.getQuizId()));

        if (questionRequestDTO.getCorrectAnswer() < 1 || questionRequestDTO.getCorrectAnswer() > 4) {
            throw new IllegalArgumentException("Correct answer must be between 1 and 4");
        }

        Question question = new Question()
                .setQuestionText(questionRequestDTO.getQuestionText())
                .setAnswer1(questionRequestDTO.getAnswer1())
                .setAnswer2(questionRequestDTO.getAnswer2())
                .setAnswer3(questionRequestDTO.getAnswer3())
                .setAnswer4(questionRequestDTO.getAnswer4())
                .setCorrectAnswer(questionRequestDTO.getCorrectAnswer())
                .setQuiz(quiz);

        Question savedQuestion = questionRepository.save(question);
        return convertToResponseDTO(savedQuestion);
    }

    public QuestionResponseDTO getQuestionById(UUID id) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question", "id", id));
        return convertToResponseDTO(question);
    }

    public List<QuestionResponseDTO> getAllQuestions() {
        return questionRepository.findAll().stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    public List<QuestionResponseDTO> getQuestionsByQuizId(UUID quizId) {
        return questionRepository.findAllByQuizId(quizId).stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    public QuestionResponseDTO updateQuestion(UUID id, QuestionRequestDTO questionRequestDTO) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question", "id", id));

        Quiz quiz = quizRepository.findById(questionRequestDTO.getQuizId())
                .orElseThrow(() -> new ResourceNotFoundException("Quiz", "id", questionRequestDTO.getQuizId()));

        if (questionRequestDTO.getCorrectAnswer() < 1 || questionRequestDTO.getCorrectAnswer() > 4) {
            throw new IllegalArgumentException("Correct answer must be between 1 and 4");
        }

        question.setQuestionText(questionRequestDTO.getQuestionText())
                .setAnswer1(questionRequestDTO.getAnswer1())
                .setAnswer2(questionRequestDTO.getAnswer2())
                .setAnswer3(questionRequestDTO.getAnswer3())
                .setAnswer4(questionRequestDTO.getAnswer4())
                .setCorrectAnswer(questionRequestDTO.getCorrectAnswer())
                .setQuiz(quiz);

        Question updatedQuestion = questionRepository.save(question);
        return convertToResponseDTO(updatedQuestion);
    }

    public void deleteQuestion(UUID id) {
        if (!questionRepository.existsById(id)) {
            throw new ResourceNotFoundException("Question", "id", id);
        }
        questionRepository.deleteById(id);
    }

    private QuestionResponseDTO convertToResponseDTO(Question question) {
        QuestionResponseDTO dto = new QuestionResponseDTO();
        dto.setId(question.getId());
        dto.setQuestionText(question.getQuestionText());
        dto.setAnswer1(question.getAnswer1());
        dto.setAnswer2(question.getAnswer2());
        dto.setAnswer3(question.getAnswer3());
        dto.setAnswer4(question.getAnswer4());
        dto.setCorrectAnswer(question.getCorrectAnswer());
        dto.setQuizId(question.getQuiz().getId());
        dto.setSubmissionIds(question.getSubmissions().stream()
                .map(submission -> submission.getId())
                .collect(Collectors.toSet()));
        return dto;
    }
} 