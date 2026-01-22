package com.genalpha.learningplatform.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.genalpha.learningplatform.model.ContentSubmission;
import com.genalpha.learningplatform.model.SubmissionStatus;

public interface ContentSubmissionRepository extends JpaRepository<ContentSubmission, UUID> {
    List<ContentSubmission> findByStatus(SubmissionStatus status);
}




