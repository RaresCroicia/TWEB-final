package com.mobylab.springbackend.repository;

import com.mobylab.springbackend.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, UUID> {
    Optional<Subject> findByName(String name);
    boolean existsByName(String name);
    
    @Query("SELECT s FROM Subject s JOIN s.enrolledUsers u WHERE u.id = :userId")
    List<Subject> findAllByEnrolledUserId(UUID userId);
    
    @Query("SELECT s FROM Subject s LEFT JOIN FETCH s.quizzes WHERE s.id = :id")
    Optional<Subject> findByIdWithQuizzes(UUID id);
} 