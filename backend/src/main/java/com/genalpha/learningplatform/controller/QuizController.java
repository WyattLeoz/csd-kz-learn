package com.genalpha.learningplatform.controller;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.genalpha.learningplatform.dto.ApiResponse;
import com.genalpha.learningplatform.dto.quiz.QuizRequest;
import com.genalpha.learningplatform.model.Quiz;
import com.genalpha.learningplatform.service.QuizService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/lessons/{lessonId}/quiz")
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('CONTRIBUTOR','ADMIN','MODERATOR')")
    public ResponseEntity<ApiResponse<Void>> createOrReplace(@PathVariable UUID lessonId,
            @RequestBody @Valid QuizRequest request) {
        quizService.createOrReplace(lessonId, request);
        return ResponseEntity.ok(new ApiResponse<>(true, "Quiz saved", null));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Quiz>> get(@PathVariable UUID lessonId) {
        Quiz quiz = quizService.getByLesson(lessonId);
        return ResponseEntity.ok(new ApiResponse<>(true, "Quiz", quiz));
    }
}




