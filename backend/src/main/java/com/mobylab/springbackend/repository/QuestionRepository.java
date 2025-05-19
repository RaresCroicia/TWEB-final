package com.mobylab.springbackend.repository;

import com.mobylab.springbackend.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;
import java.util.Optional;

@Repository
public interface QuestionRepository extends JpaRepository<Question, UUID> {
    List<Question> findByQuizId(UUID quizId);
    
    @Query("SELECT q FROM Question q LEFT JOIN FETCH q.submissions WHERE q.id = :id")
    Optional<Question> findByIdWithSubmissions(UUID id);
    
    @Query("SELECT COUNT(q) FROM Question q WHERE q.quiz.id = :quizId")
    long countByQuizId(UUID quizId);

    List<Question> findAllByQuizId(UUID quizId);
} 