package com.genalpha.learningplatform.controller;

import java.security.Principal;
import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.genalpha.learningplatform.dto.ApiResponse;
import com.genalpha.learningplatform.dto.concept.ConceptRequest;
import com.genalpha.learningplatform.dto.concept.ConceptResponse;
import com.genalpha.learningplatform.model.User;
import com.genalpha.learningplatform.repository.UserRepository;
import com.genalpha.learningplatform.service.ConceptService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/concepts")
public class ConceptController {

    private final ConceptService conceptService;
    private final UserRepository userRepository;

    public ConceptController(ConceptService conceptService, UserRepository userRepository) {
        this.conceptService = conceptService;
        this.userRepository = userRepository;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('CONTRIBUTOR','ADMIN','MODERATOR')")
    public ResponseEntity<ApiResponse<ConceptResponse>> create(@RequestBody @Valid ConceptRequest request,
            Principal principal) {
        UUID userId = currentUserId(principal);
        ConceptResponse response = conceptService.create(userId, request);
        return ResponseEntity.ok(new ApiResponse<>(true, "Concept created", response));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('CONTRIBUTOR','ADMIN','MODERATOR')")
    public ResponseEntity<ApiResponse<ConceptResponse>> update(@PathVariable UUID id,
            @RequestBody @Valid ConceptRequest request,
            Principal principal) {
        UUID userId = currentUserId(principal);
        ConceptResponse response = conceptService.update(id, userId, request);
        return ResponseEntity.ok(new ApiResponse<>(true, "Concept updated", response));
    }

    @PostMapping("/{id}/submit")
    @PreAuthorize("hasAnyRole('CONTRIBUTOR','ADMIN','MODERATOR')")
    public ResponseEntity<ApiResponse<ConceptResponse>> submit(@PathVariable UUID id, Principal principal) {
        UUID userId = currentUserId(principal);
        ConceptResponse response = conceptService.submit(id, userId);
        return ResponseEntity.ok(new ApiResponse<>(true, "Concept submitted", response));
    }

    @PostMapping("/{id}/approve")
    @PreAuthorize("hasAnyRole('MODERATOR','ADMIN')")
    public ResponseEntity<ApiResponse<ConceptResponse>> approve(@PathVariable UUID id) {
        ConceptResponse response = conceptService.approve(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Concept approved", response));
    }

    @PostMapping("/{id}/reject")
    @PreAuthorize("hasAnyRole('MODERATOR','ADMIN')")
    public ResponseEntity<ApiResponse<ConceptResponse>> reject(@PathVariable UUID id) {
        ConceptResponse response = conceptService.reject(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Concept rejected", response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ConceptResponse>>> listApproved() {
        List<ConceptResponse> responses = conceptService.listApproved();
        return ResponseEntity.ok(new ApiResponse<>(true, "Approved concepts", responses));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ConceptResponse>> get(@PathVariable UUID id) {
        ConceptResponse response = conceptService.get(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Concept details", response));
    }

    private UUID currentUserId(Principal principal) {
        User user = userRepository.findByEmail(principal.getName())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return user.getId();
    }
}




