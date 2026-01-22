package com.genalpha.learningplatform.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.genalpha.learningplatform.model.QuizAttempt;

public interface QuizAttemptRepository extends JpaRepository<QuizAttempt, UUID> {
    List<QuizAttempt> findByQuizId(UUID quizId);
    Optional<QuizAttempt> findTopByUserIdAndQuizIdOrderByCompletedAtDesc(UUID userId, UUID quizId);
}




