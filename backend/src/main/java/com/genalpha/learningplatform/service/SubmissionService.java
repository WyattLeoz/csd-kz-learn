package com.genalpha.learningplatform.service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.genalpha.learningplatform.dto.submission.ReviewRequest;
import com.genalpha.learningplatform.dto.submission.SubmissionRequest;
import com.genalpha.learningplatform.dto.submission.SubmissionResponse;
import com.genalpha.learningplatform.exception.ResourceNotFoundException;
import com.genalpha.learningplatform.model.ContentSubmission;
import com.genalpha.learningplatform.model.SubmissionStatus;
import com.genalpha.learningplatform.repository.ContentSubmissionRepository;

@Service
public class SubmissionService {

    private final ContentSubmissionRepository submissionRepository;

    public SubmissionService(ContentSubmissionRepository submissionRepository) {
        this.submissionRepository = submissionRepository;
    }

    @Transactional
    public SubmissionResponse create(UUID userId, SubmissionRequest request) {
        java.util.Objects.requireNonNull(userId, "userId");
        java.util.Objects.requireNonNull(request.getContentType(), "contentType");
        ContentSubmission submission = new ContentSubmission();
        submission.setContentType(request.getContentType());
        submission.setContentId(request.getContentId());
        submission.setTitle(request.getTitle());
        submission.setContent(request.getContent());
        submission.setSubmittedBy(userId);
        submission.setStatus(SubmissionStatus.PENDING);
        return toResponse(submissionRepository.save(submission));
    }

    @Transactional(readOnly = true)
    public List<SubmissionResponse> listPending() {
        return submissionRepository.findByStatus(SubmissionStatus.PENDING)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public SubmissionResponse review(UUID submissionId, UUID moderatorId, ReviewRequest request) {
        ContentSubmission submission = submissionRepository.findById(
                java.util.Objects.requireNonNull(submissionId, "submissionId"))
                .orElseThrow(() -> new ResourceNotFoundException("Submission not found"));
        submission.setStatus(request.getStatus());
        submission.setReviewNotes(request.getReviewNotes());
        submission.setReviewedBy(moderatorId);
        submission.setReviewedAt(Instant.now());
        return toResponse(submission);
    }

    private SubmissionResponse toResponse(ContentSubmission submission) {
        SubmissionResponse response = new SubmissionResponse();
        response.setId(submission.getId());
        response.setContentType(submission.getContentType());
        response.setContentId(submission.getContentId());
        response.setTitle(submission.getTitle());
        response.setContent(submission.getContent());
        response.setStatus(submission.getStatus());
        response.setReviewNotes(submission.getReviewNotes());
        response.setSubmittedBy(submission.getSubmittedBy());
        response.setReviewedBy(submission.getReviewedBy());
        response.setReviewedAt(submission.getReviewedAt());
        return response;
    }
}

