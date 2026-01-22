package com.genalpha.learningplatform.controller;

import java.security.Principal;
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
import com.genalpha.learningplatform.dto.quiz.QuizAttemptRequest;
import com.genalpha.learningplatform.dto.quiz.QuizAttemptResponse;
import com.genalpha.learningplatform.model.User;
import com.genalpha.learningplatform.repository.UserRepository;
import com.genalpha.learningplatform.service.QuizAttemptService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/lessons/{lessonId}/quiz/attempts")
public class QuizAttemptController {

    private final QuizAttemptService quizAttemptService;
    private final UserRepository userRepository;

    public QuizAttemptController(QuizAttemptService quizAttemptService, UserRepository userRepository) {
        this.quizAttemptService = quizAttemptService;
        this.userRepository = userRepository;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('LEARNER','CONTRIBUTOR','ADMIN','MODERATOR')")
    public ResponseEntity<ApiResponse<QuizAttemptResponse>> attempt(@PathVariable UUID lessonId,
            @RequestBody @Valid QuizAttemptRequest request,
            Principal principal) {
        UUID userId = currentUserId(principal);
        QuizAttemptResponse response = quizAttemptService.attempt(userId, lessonId, request);
        return ResponseEntity.ok(new ApiResponse<>(true, "Attempt recorded", response));
    }

    @GetMapping("/latest")
    @PreAuthorize("hasAnyRole('LEARNER','CONTRIBUTOR','ADMIN','MODERATOR')")
    public ResponseEntity<ApiResponse<QuizAttemptResponse>> latest(@PathVariable UUID lessonId, Principal principal) {
        UUID userId = currentUserId(principal);
        QuizAttemptResponse response = quizAttemptService.latest(userId, lessonId);
        return ResponseEntity.ok(new ApiResponse<>(true, "Latest attempt", response));
    }

    private UUID currentUserId(Principal principal) {
        User user = userRepository.findByEmail(principal.getName())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return user.getId();
    }
}




