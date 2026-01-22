package com.genalpha.learningplatform.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.genalpha.learningplatform.model.Achievement;

public interface AchievementRepository extends JpaRepository<Achievement, UUID> {
}




