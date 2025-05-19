package com.mobylab.springbackend.repository;

import com.mobylab.springbackend.entity.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface QuizRepository extends JpaRepository<Quiz, UUID> {
    List<Quiz> findBySubjectId(UUID subjectId);
    
    @Query("SELECT q FROM Quiz q LEFT JOIN FETCH q.questions WHERE q.id = :id")
    Optional<Quiz> findByIdWithQuestions(UUID id);
    
    @Query("SELECT q FROM Quiz q LEFT JOIN FETCH q.questions LEFT JOIN FETCH q.submissions WHERE q.id = :id")
    Optional<Quiz> findByIdWithQuestionsAndSubmissions(UUID id);
    
    boolean existsByNameAndSubjectId(String name, UUID subjectId);

    List<Quiz> findAllBySubjectId(UUID subjectId);
} 