package com.genalpha.learningplatform.dto.flag;

import java.time.Instant;
import java.util.UUID;

import com.genalpha.learningplatform.model.ContentType;
import com.genalpha.learningplatform.model.FlagReason;
import com.genalpha.learningplatform.model.FlagStatus;

public class FlagResponse {
    private UUID id;
    private ContentType contentType;
    private UUID contentId;
    private FlagReason reason;
    private String description;
    private FlagStatus status;
    private UUID flaggedBy;
    private UUID resolvedBy;
    private Instant resolvedAt;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public ContentType getContentType() {
        return contentType;
    }

    public void setContentType(ContentType contentType) {
        this.contentType = contentType;
    }

    public UUID getContentId() {
        return contentId;
    }

    public void setContentId(UUID contentId) {
        this.contentId = contentId;
    }

    public FlagReason getReason() {
        return reason;
    }

    public void setReason(FlagReason reason) {
        this.reason = reason;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public FlagStatus getStatus() {
        return status;
    }

    public void setStatus(FlagStatus status) {
        this.status = status;
    }

    public UUID getFlaggedBy() {
        return flaggedBy;
    }

    public void setFlaggedBy(UUID flaggedBy) {
        this.flaggedBy = flaggedBy;
    }

    public UUID getResolvedBy() {
        return resolvedBy;
    }

    public void setResolvedBy(UUID resolvedBy) {
        this.resolvedBy = resolvedBy;
    }

    public Instant getResolvedAt() {
        return resolvedAt;
    }

    public void setResolvedAt(Instant resolvedAt) {
        this.resolvedAt = resolvedAt;
    }
}




