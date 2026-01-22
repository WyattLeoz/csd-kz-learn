package com.genalpha.learningplatform.dto.flag;

import com.genalpha.learningplatform.model.FlagStatus;

import jakarta.validation.constraints.NotNull;

public class ResolveFlagRequest {

    @NotNull
    private FlagStatus status;

    public FlagStatus getStatus() {
        return status;
    }

    public void setStatus(FlagStatus status) {
        this.status = status;
    }
}




