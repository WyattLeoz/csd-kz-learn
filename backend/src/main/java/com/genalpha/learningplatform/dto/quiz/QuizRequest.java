package com.genalpha.learningplatform.dto.quiz;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class QuizRequest {

    @NotBlank
    @Size(max = 200)
    private String title;

    private String description;

    private Integer passingScore = 70;

    private List<QuizQuestionRequest> questions;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getPassingScore() {
        return passingScore;
    }

    public void setPassingScore(Integer passingScore) {
        this.passingScore = passingScore;
    }

    public List<QuizQuestionRequest> getQuestions() {
        return questions;
    }

    public void setQuestions(List<QuizQuestionRequest> questions) {
        this.questions = questions;
    }
}




