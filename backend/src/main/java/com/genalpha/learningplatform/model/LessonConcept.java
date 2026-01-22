package com.genalpha.learningplatform.model;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name = "lesson_concepts")
public class LessonConcept {

    @EmbeddedId
    private LessonConceptId id = new LessonConceptId();

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("lessonId")
    @JoinColumn(name = "lesson_id")
    private Lesson lesson;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("conceptId")
    @JoinColumn(name = "concept_id")
    private Concept concept;

    @Column(name = "order_index", nullable = false)
    private int orderIndex;

    public LessonConceptId getId() {
        return id;
    }

    public void setId(LessonConceptId id) {
        this.id = id;
    }

    public Lesson getLesson() {
        return lesson;
    }

    public void setLesson(Lesson lesson) {
        this.lesson = lesson;
    }

    public Concept getConcept() {
        return concept;
    }

    public void setConcept(Concept concept) {
        this.concept = concept;
    }

    public int getOrderIndex() {
        return orderIndex;
    }

    public void setOrderIndex(int orderIndex) {
        this.orderIndex = orderIndex;
    }

    public static class LessonConceptId implements Serializable {
        private UUID lessonId;
        private UUID conceptId;

        public LessonConceptId() {
        }

        public LessonConceptId(UUID lessonId, UUID conceptId) {
            this.lessonId = lessonId;
            this.conceptId = conceptId;
        }

        public UUID getLessonId() {
            return lessonId;
        }

        public void setLessonId(UUID lessonId) {
            this.lessonId = lessonId;
        }

        public UUID getConceptId() {
            return conceptId;
        }

        public void setConceptId(UUID conceptId) {
            this.conceptId = conceptId;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o)
                return true;
            if (!(o instanceof LessonConceptId))
                return false;
            LessonConceptId that = (LessonConceptId) o;
            return Objects.equals(lessonId, that.lessonId) && Objects.equals(conceptId, that.conceptId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(lessonId, conceptId);
        }
    }
}




