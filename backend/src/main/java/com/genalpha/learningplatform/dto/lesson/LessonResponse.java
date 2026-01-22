package com.genalpha.learningplatform.dto.lesson;

import java.util.UUID;

import com.genalpha.learningplatform.model.Difficulty;
import com.genalpha.learningplatform.model.LessonStatus;

public class LessonResponse {
    private UUID id;
    private String title;
    private String slug;
    private String description;
    private String[] learningObjectives;
    private Difficulty difficulty;
    private Integer estimatedDuration;
    private LessonStatus status;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String[] getLearningObjectives() {
        return learningObjectives;
    }

    public void setLearningObjectives(String[] learningObjectives) {
        this.learningObjectives = learningObjectives;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    public Integer getEstimatedDuration() {
        return estimatedDuration;
    }

    public void setEstimatedDuration(Integer estimatedDuration) {
        this.estimatedDuration = estimatedDuration;
    }

    public LessonStatus getStatus() {
        return status;
    }

    public void setStatus(LessonStatus status) {
        this.status = status;
    }
}




