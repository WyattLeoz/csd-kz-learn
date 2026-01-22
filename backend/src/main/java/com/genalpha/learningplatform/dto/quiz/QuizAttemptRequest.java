package com.genalpha.learningplatform.dto.quiz;

import java.util.Map;
import java.util.UUID;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class QuizAttemptRequest {

    @NotNull
    @NotEmpty
    private Map<UUID, String> answers;

    public Map<UUID, String> getAnswers() {
        return answers;
    }

    public void setAnswers(Map<UUID, String> answers) {
        this.answers = answers;
    }
}




