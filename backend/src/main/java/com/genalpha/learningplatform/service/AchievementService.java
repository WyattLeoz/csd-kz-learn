package com.genalpha.learningplatform.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.genalpha.learningplatform.model.Achievement;
import com.genalpha.learningplatform.model.UserAchievement;
import com.genalpha.learningplatform.repository.AchievementRepository;
import com.genalpha.learningplatform.repository.UserAchievementRepository;

@Service
public class AchievementService {

    private final AchievementRepository achievementRepository;
    private final UserAchievementRepository userAchievementRepository;

    public AchievementService(AchievementRepository achievementRepository,
            UserAchievementRepository userAchievementRepository) {
        this.achievementRepository = achievementRepository;
        this.userAchievementRepository = userAchievementRepository;
    }

    @Transactional(readOnly = true)
    public List<Achievement> listAll() {
        return achievementRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<UserAchievement> listForUser(UUID userId) {
        return userAchievementRepository.findByUserId(userId);
    }
}




