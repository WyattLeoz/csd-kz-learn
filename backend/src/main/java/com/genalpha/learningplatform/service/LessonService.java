package com.genalpha.learningplatform.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.genalpha.learningplatform.dto.lesson.LessonConceptRequest;
import com.genalpha.learningplatform.dto.lesson.LessonRequest;
import com.genalpha.learningplatform.dto.lesson.LessonResponse;
import com.genalpha.learningplatform.exception.ResourceNotFoundException;
import com.genalpha.learningplatform.model.Concept;
import com.genalpha.learningplatform.model.Lesson;
import com.genalpha.learningplatform.model.LessonConcept;
import com.genalpha.learningplatform.model.LessonConcept.LessonConceptId;
import com.genalpha.learningplatform.model.LessonStatus;
import com.genalpha.learningplatform.repository.ConceptRepository;
import com.genalpha.learningplatform.repository.LessonConceptRepository;
import com.genalpha.learningplatform.repository.LessonRepository;

@Service
public class LessonService {

    private final LessonRepository lessonRepository;
    private final LessonConceptRepository lessonConceptRepository;
    private final ConceptRepository conceptRepository;

    public LessonService(LessonRepository lessonRepository,
            LessonConceptRepository lessonConceptRepository,
            ConceptRepository conceptRepository) {
        this.lessonRepository = lessonRepository;
        this.lessonConceptRepository = lessonConceptRepository;
        this.conceptRepository = conceptRepository;
    }

    @Transactional
    public LessonResponse create(UUID userId, LessonRequest request) {
        java.util.Objects.requireNonNull(userId, "userId");
        if (lessonRepository.existsBySlug(request.getSlug())) {
            throw new IllegalArgumentException("Lesson slug already exists");
        }
        Lesson lesson = new Lesson();
        mapRequest(request, lesson);
        lesson.setCreatedBy(userId);
        lesson.setStatus(LessonStatus.DRAFT);
        return toResponse(lessonRepository.save(lesson));
    }

    @Transactional
    public LessonResponse update(UUID id, UUID userId, LessonRequest request) {
        java.util.Objects.requireNonNull(id, "id");
        java.util.Objects.requireNonNull(userId, "userId");
        Lesson lesson = getEntity(id);
        if (!lesson.getCreatedBy().equals(userId)) {
            throw new IllegalArgumentException("Only the author can update this lesson");
        }
        mapRequest(request, lesson);
        lesson.setStatus(LessonStatus.DRAFT);
        return toResponse(lesson);
    }

    @Transactional
    public LessonResponse publish(UUID id) {
        java.util.Objects.requireNonNull(id, "id");
        Lesson lesson = getEntity(id);
        lesson.setStatus(LessonStatus.PUBLISHED);
        return toResponse(lesson);
    }

    @Transactional
    public void addConcept(UUID lessonId, LessonConceptRequest request) {
        java.util.Objects.requireNonNull(lessonId, "lessonId");
        Lesson lesson = getEntity(lessonId);
        UUID conceptId = java.util.Objects.requireNonNull(request.getConceptId(), "conceptId");
        Concept concept = conceptRepository.findById(conceptId)
                .orElseThrow(() -> new ResourceNotFoundException("Concept not found"));

        UUID lessonKey = java.util.Objects.requireNonNull(lesson.getId(), "lesson id");
        UUID conceptKey = java.util.Objects.requireNonNull(concept.getId(), "concept id");

        LessonConcept link = new LessonConcept();
        link.setId(new LessonConceptId(lessonKey, conceptKey));
        link.setLesson(lesson);
        link.setConcept(concept);
        link.setOrderIndex(request.getOrderIndex());
        lessonConceptRepository.save(link);
    }

    @Transactional(readOnly = true)
    public List<LessonResponse> listPublished() {
        return lessonRepository.findByStatus(LessonStatus.PUBLISHED)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public LessonResponse get(UUID id) {
        return toResponse(getEntity(id));
    }

    private Lesson getEntity(UUID id) {
        java.util.Objects.requireNonNull(id, "id");
        return lessonRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lesson not found"));
    }

    private void mapRequest(LessonRequest request, Lesson lesson) {
        lesson.setTitle(request.getTitle());
        lesson.setSlug(request.getSlug());
        lesson.setDescription(request.getDescription());
        lesson.setLearningObjectives(request.getLearningObjectives());
        lesson.setDifficulty(request.getDifficulty());
        lesson.setEstimatedDuration(request.getEstimatedDuration());
    }

    private LessonResponse toResponse(Lesson lesson) {
        LessonResponse response = new LessonResponse();
        response.setId(lesson.getId());
        response.setTitle(lesson.getTitle());
        response.setSlug(lesson.getSlug());
        response.setDescription(lesson.getDescription());
        response.setLearningObjectives(lesson.getLearningObjectives());
        response.setDifficulty(lesson.getDifficulty());
        response.setEstimatedDuration(lesson.getEstimatedDuration());
        response.setStatus(lesson.getStatus());
        return response;
    }
}

