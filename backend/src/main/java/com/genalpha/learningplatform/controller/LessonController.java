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
import com.genalpha.learningplatform.dto.lesson.LessonConceptRequest;
import com.genalpha.learningplatform.dto.lesson.LessonRequest;
import com.genalpha.learningplatform.dto.lesson.LessonResponse;
import com.genalpha.learningplatform.model.User;
import com.genalpha.learningplatform.repository.UserRepository;
import com.genalpha.learningplatform.service.LessonService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/lessons")
public class LessonController {

    private final LessonService lessonService;
    private final UserRepository userRepository;

    public LessonController(LessonService lessonService, UserRepository userRepository) {
        this.lessonService = lessonService;
        this.userRepository = userRepository;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('CONTRIBUTOR','ADMIN','MODERATOR')")
    public ResponseEntity<ApiResponse<LessonResponse>> create(@RequestBody @Valid LessonRequest request,
            Principal principal) {
        UUID userId = currentUserId(principal);
        LessonResponse response = lessonService.create(userId, request);
        return ResponseEntity.ok(new ApiResponse<>(true, "Lesson created", response));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('CONTRIBUTOR','ADMIN','MODERATOR')")
    public ResponseEntity<ApiResponse<LessonResponse>> update(@PathVariable UUID id,
            @RequestBody @Valid LessonRequest request,
            Principal principal) {
        UUID userId = currentUserId(principal);
        LessonResponse response = lessonService.update(id, userId, request);
        return ResponseEntity.ok(new ApiResponse<>(true, "Lesson updated", response));
    }

    @PostMapping("/{id}/publish")
    @PreAuthorize("hasAnyRole('MODERATOR','ADMIN')")
    public ResponseEntity<ApiResponse<LessonResponse>> publish(@PathVariable UUID id) {
        LessonResponse response = lessonService.publish(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Lesson published", response));
    }

    @PostMapping("/{id}/concepts")
    @PreAuthorize("hasAnyRole('CONTRIBUTOR','ADMIN','MODERATOR')")
    public ResponseEntity<ApiResponse<Void>> addConcept(@PathVariable UUID id,
            @RequestBody @Valid LessonConceptRequest request) {
        lessonService.addConcept(id, request);
        return ResponseEntity.ok(new ApiResponse<>(true, "Concept added to lesson", null));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<LessonResponse>>> list() {
        List<LessonResponse> responses = lessonService.listPublished();
        return ResponseEntity.ok(new ApiResponse<>(true, "Published lessons", responses));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<LessonResponse>> get(@PathVariable UUID id) {
        LessonResponse response = lessonService.get(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Lesson details", response));
    }

    private UUID currentUserId(Principal principal) {
        User user = userRepository.findByEmail(principal.getName())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return user.getId();
    }
}




