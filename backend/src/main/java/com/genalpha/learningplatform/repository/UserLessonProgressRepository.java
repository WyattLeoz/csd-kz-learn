package com.genalpha.learningplatform.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.genalpha.learningplatform.model.UserLessonProgress;

public interface UserLessonProgressRepository extends JpaRepository<UserLessonProgress, UUID> {
    Optional<UserLessonProgress> findByUserIdAndLessonId(UUID userId, UUID lessonId);
}




