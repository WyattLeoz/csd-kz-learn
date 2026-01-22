package com.genalpha.learningplatform.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.genalpha.learningplatform.model.Lesson;
import com.genalpha.learningplatform.model.LessonStatus;

public interface LessonRepository extends JpaRepository<Lesson, UUID> {
    Optional<Lesson> findBySlug(String slug);
    List<Lesson> findByStatus(LessonStatus status);
    boolean existsBySlug(String slug);
}




