package com.genalpha.learningplatform.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.genalpha.learningplatform.model.ContentFlag;
import com.genalpha.learningplatform.model.FlagStatus;

public interface ContentFlagRepository extends JpaRepository<ContentFlag, UUID> {
    List<ContentFlag> findByStatus(FlagStatus status);
}




