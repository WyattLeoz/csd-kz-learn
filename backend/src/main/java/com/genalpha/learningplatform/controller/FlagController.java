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
import com.genalpha.learningplatform.dto.flag.FlagRequest;
import com.genalpha.learningplatform.dto.flag.FlagResponse;
import com.genalpha.learningplatform.dto.flag.ResolveFlagRequest;
import com.genalpha.learningplatform.model.User;
import com.genalpha.learningplatform.repository.UserRepository;
import com.genalpha.learningplatform.service.FlagService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/flags")
public class FlagController {

    private final FlagService flagService;
    private final UserRepository userRepository;

    public FlagController(FlagService flagService, UserRepository userRepository) {
        this.flagService = flagService;
        this.userRepository = userRepository;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<FlagResponse>> create(@RequestBody @Valid FlagRequest request,
            Principal principal) {
        UUID userId = currentUserId(principal);
        FlagResponse response = flagService.create(userId, request);
        return ResponseEntity.ok(new ApiResponse<>(true, "Flag submitted", response));
    }

    @GetMapping("/pending")
    @PreAuthorize("hasAnyRole('MODERATOR','ADMIN')")
    public ResponseEntity<ApiResponse<List<FlagResponse>>> listPending() {
        List<FlagResponse> responses = flagService.listPending();
        return ResponseEntity.ok(new ApiResponse<>(true, "Pending flags", responses));
    }

    @PostMapping("/{id}/resolve")
    @PreAuthorize("hasAnyRole('MODERATOR','ADMIN')")
    public ResponseEntity<ApiResponse<FlagResponse>> resolve(@PathVariable UUID id,
            @RequestBody @Valid ResolveFlagRequest request,
            Principal principal) {
        UUID moderatorId = currentUserId(principal);
        FlagResponse response = flagService.resolve(id, moderatorId, request);
        return ResponseEntity.ok(new ApiResponse<>(true, "Flag updated", response));
    }

    private UUID currentUserId(Principal principal) {
        User user = userRepository.findByEmail(principal.getName())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return user.getId();
    }
}




