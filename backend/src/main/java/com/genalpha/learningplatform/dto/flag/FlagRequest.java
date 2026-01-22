package com.genalpha.learningplatform.dto.flag;

import java.util.UUID;

import com.genalpha.learningplatform.model.ContentType;
import com.genalpha.learningplatform.model.FlagReason;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class FlagRequest {

    @NotNull
    private ContentType contentType;

    @NotNull
    private UUID contentId;

    @NotNull
    private FlagReason reason;

    @NotBlank
    @Size(max = 255)
    private String description;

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
}




