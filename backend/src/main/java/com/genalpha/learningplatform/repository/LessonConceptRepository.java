package com.genalpha.learningplatform.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.genalpha.learningplatform.model.LessonConcept;
import com.genalpha.learningplatform.model.LessonConcept.LessonConceptId;

public interface LessonConceptRepository extends JpaRepository<LessonConcept, LessonConceptId> {
    List<LessonConcept> findByLessonIdOrderByOrderIndex(java.util.UUID lessonId);
}




