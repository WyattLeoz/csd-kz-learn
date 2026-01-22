package com.genalpha.learningplatform.controller;

import java.security.Principal;
import java.util.List;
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
import com.genalpha.learningplatform.dto.submission.ReviewRequest;
import com.genalpha.learningplatform.dto.submission.SubmissionRequest;
import com.genalpha.learningplatform.dto.submission.SubmissionResponse;
import com.genalpha.learningplatform.model.User;
import com.genalpha.learningplatform.repository.UserRepository;
import com.genalpha.learningplatform.service.SubmissionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/submissions")
public class SubmissionController {

    private final SubmissionService submissionService;
    private final UserRepository userRepository;

    public SubmissionController(SubmissionService submissionService, UserRepository userRepository) {
        this.submissionService = submissionService;
        this.userRepository = userRepository;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('CONTRIBUTOR','ADMIN','MODERATOR')")
    public ResponseEntity<ApiResponse<SubmissionResponse>> submit(@RequestBody @Valid SubmissionRequest request,
            Principal principal) {
        UUID userId = currentUserId(principal);
        SubmissionResponse response = submissionService.create(userId, request);
        return ResponseEntity.ok(new ApiResponse<>(true, "Submission created", response));
    }

    @GetMapping("/pending")
    @PreAuthorize("hasAnyRole('MODERATOR','ADMIN')")
    public ResponseEntity<ApiResponse<List<SubmissionResponse>>> pending() {
        List<SubmissionResponse> responses = submissionService.listPending();
        return ResponseEntity.ok(new ApiResponse<>(true, "Pending submissions", responses));
    }

    @PostMapping("/{id}/review")
    @PreAuthorize("hasAnyRole('MODERATOR','ADMIN')")
    public ResponseEntity<ApiResponse<SubmissionResponse>> review(@PathVariable UUID id,
            @RequestBody @Valid ReviewRequest request,
            Principal principal) {
        UUID moderatorId = currentUserId(principal);
        SubmissionResponse response = submissionService.review(id, moderatorId, request);
        return ResponseEntity.ok(new ApiResponse<>(true, "Submission reviewed", response));
    }

    private UUID currentUserId(Principal principal) {
        User user = userRepository.findByEmail(principal.getName())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return user.getId();
    }
}




