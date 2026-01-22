package com.genalpha.learningplatform.service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.genalpha.learningplatform.dto.flag.FlagRequest;
import com.genalpha.learningplatform.dto.flag.FlagResponse;
import com.genalpha.learningplatform.dto.flag.ResolveFlagRequest;
import com.genalpha.learningplatform.exception.ResourceNotFoundException;
import com.genalpha.learningplatform.model.ContentFlag;
import com.genalpha.learningplatform.model.FlagStatus;
import com.genalpha.learningplatform.repository.ContentFlagRepository;

@Service
public class FlagService {

    private final ContentFlagRepository contentFlagRepository;

    public FlagService(ContentFlagRepository contentFlagRepository) {
        this.contentFlagRepository = contentFlagRepository;
    }

    @Transactional
    public FlagResponse create(UUID userId, FlagRequest request) {
        java.util.Objects.requireNonNull(userId, "userId");
        ContentFlag flag = new ContentFlag();
        flag.setContentType(request.getContentType());
        UUID contentId = java.util.Objects.requireNonNull(request.getContentId(), "contentId");
        flag.setContentId(contentId);
        flag.setReason(request.getReason());
        flag.setDescription(request.getDescription());
        flag.setFlaggedBy(userId);
        flag.setStatus(FlagStatus.PENDING);
        return toResponse(contentFlagRepository.save(flag));
    }

    @Transactional(readOnly = true)
    public List<FlagResponse> listPending() {
        return contentFlagRepository.findByStatus(FlagStatus.PENDING)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public FlagResponse resolve(UUID flagId, UUID moderatorId, ResolveFlagRequest request) {
        java.util.Objects.requireNonNull(flagId, "flagId");
        java.util.Objects.requireNonNull(moderatorId, "moderatorId");
        ContentFlag flag = contentFlagRepository.findById(flagId)
                .orElseThrow(() -> new ResourceNotFoundException("Flag not found"));
        flag.setStatus(request.getStatus());
        flag.setResolvedBy(moderatorId);
        flag.setResolvedAt(Instant.now());
        return toResponse(flag);
    }

    private FlagResponse toResponse(ContentFlag flag) {
        FlagResponse response = new FlagResponse();
        response.setId(flag.getId());
        response.setContentType(flag.getContentType());
        response.setContentId(flag.getContentId());
        response.setReason(flag.getReason());
        response.setDescription(flag.getDescription());
        response.setStatus(flag.getStatus());
        response.setFlaggedBy(flag.getFlaggedBy());
        response.setResolvedBy(flag.getResolvedBy());
        response.setResolvedAt(flag.getResolvedAt());
        return response;
    }
}

