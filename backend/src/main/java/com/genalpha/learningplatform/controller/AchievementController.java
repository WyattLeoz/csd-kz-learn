package com.genalpha.learningplatform.controller;

import java.security.Principal;
import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.genalpha.learningplatform.dto.ApiResponse;
import com.genalpha.learningplatform.model.Achievement;
import com.genalpha.learningplatform.model.User;
import com.genalpha.learningplatform.model.UserAchievement;
import com.genalpha.learningplatform.repository.UserRepository;
import com.genalpha.learningplatform.service.AchievementService;

@RestController
@RequestMapping("/achievements")
public class AchievementController {

    private final AchievementService achievementService;
    private final UserRepository userRepository;

    public AchievementController(AchievementService achievementService, UserRepository userRepository) {
        this.achievementService = achievementService;
        this.userRepository = userRepository;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Achievement>>> listAll() {
        List<Achievement> achievements = achievementService.listAll();
        return ResponseEntity.ok(new ApiResponse<>(true, "Achievements", achievements));
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<List<UserAchievement>>> myAchievements(Principal principal) {
        UUID userId = currentUserId(principal);
        List<UserAchievement> achievements = achievementService.listForUser(userId);
        return ResponseEntity.ok(new ApiResponse<>(true, "My achievements", achievements));
    }

    private UUID currentUserId(Principal principal) {
        User user = userRepository.findByEmail(principal.getName())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return user.getId();
    }
}




