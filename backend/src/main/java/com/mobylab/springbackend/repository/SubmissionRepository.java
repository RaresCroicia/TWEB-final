package com.mobylab.springbackend.repository;

import com.mobylab.springbackend.entity.Submission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SubmissionRepository extends JpaRepository<Submission, UUID> {
    List<Submission> findAllByUserId(UUID userId);
    List<Submission> findAllByQuizId(UUID quizId);
    List<Submission> findAllByQuestionId(UUID questionId);
    
    @Query("SELECT s FROM Submission s WHERE s.user.id = :userId AND s.quiz.id = :quizId")
    List<Submission> findByUserIdAndQuizId(UUID userId, UUID quizId);
    
    @Query("SELECT COUNT(s) FROM Submission s WHERE s.user.id = :userId AND s.quiz.id = :quizId AND s.isCorrect = true")
    long countCorrectSubmissionsByUserIdAndQuizId(UUID userId, UUID quizId);
    
    @Query("SELECT COUNT(s) FROM Submission s WHERE s.quiz.id = :quizId AND s.isCorrect = true")
    long countCorrectSubmissionsByQuizId(UUID quizId);
    
    boolean existsByUserIdAndQuestionId(UUID userId, UUID questionId);
} 