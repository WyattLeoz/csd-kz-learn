package com.genalpha.learningplatform.controller;

import java.security.Principal;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.genalpha.learningplatform.dto.ApiResponse;
import com.genalpha.learningplatform.dto.progress.ProgressUpdateRequest;
import com.genalpha.learningplatform.model.User;
import com.genalpha.learningplatform.repository.UserRepository;
import com.genalpha.learningplatform.service.ProgressService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/lessons/{lessonId}/progress")
public class ProgressController {

    private final ProgressService progressService;
    private final UserRepository userRepository;

    public ProgressController(ProgressService progressService, UserRepository userRepository) {
        this.progressService = progressService;
        this.userRepository = userRepository;
    }

    @PostMapping("/enroll")
    @PreAuthorize("hasRole('LEARNER') or hasRole('CONTRIBUTOR') or hasRole('ADMIN') or hasRole('MODERATOR')")
    public ResponseEntity<ApiResponse<Void>> enroll(@PathVariable UUID lessonId, Principal principal) {
        UUID userId = currentUserId(principal);
        progressService.enroll(userId, lessonId);
        return ResponseEntity.ok(new ApiResponse<>(true, "Enrolled", null));
    }

    @PutMapping
    @PreAuthorize("hasRole('LEARNER') or hasRole('CONTRIBUTOR') or hasRole('ADMIN') or hasRole('MODERATOR')")
    public ResponseEntity<ApiResponse<Void>> update(@PathVariable UUID lessonId,
            @RequestBody @Valid ProgressUpdateRequest request,
            Principal principal) {
        UUID userId = currentUserId(principal);
        progressService.update(userId, lessonId, request);
        return ResponseEntity.ok(new ApiResponse<>(true, "Progress updated", null));
    }

    private UUID currentUserId(Principal principal) {
        User user = userRepository.findByEmail(principal.getName())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return user.getId();
    }
}




