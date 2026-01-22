package com.genalpha.learningplatform.dto.progress;

import com.genalpha.learningplatform.model.ProgressStatus;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class ProgressUpdateRequest {

    @NotNull
    private ProgressStatus status;

    @Min(0)
    @Max(100)
    private Integer progressPercentage;

    private Integer score;

    private Integer currentConceptIndex;

    public ProgressStatus getStatus() {
        return status;
    }

    public void setStatus(ProgressStatus status) {
        this.status = status;
    }

    public Integer getProgressPercentage() {
        return progressPercentage;
    }

    public void setProgressPercentage(Integer progressPercentage) {
        this.progressPercentage = progressPercentage;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public Integer getCurrentConceptIndex() {
        return currentConceptIndex;
    }

    public void setCurrentConceptIndex(Integer currentConceptIndex) {
        this.currentConceptIndex = currentConceptIndex;
    }
}




