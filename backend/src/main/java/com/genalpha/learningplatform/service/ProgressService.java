package com.genalpha.learningplatform.service;

import java.time.Instant;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.genalpha.learningplatform.dto.progress.ProgressUpdateRequest;
import com.genalpha.learningplatform.exception.ResourceNotFoundException;
import com.genalpha.learningplatform.model.Lesson;
import com.genalpha.learningplatform.model.ProgressStatus;
import com.genalpha.learningplatform.model.User;
import com.genalpha.learningplatform.model.UserLessonProgress;
import com.genalpha.learningplatform.repository.LessonRepository;
import com.genalpha.learningplatform.repository.UserLessonProgressRepository;
import com.genalpha.learningplatform.repository.UserRepository;

@Service
public class ProgressService {

    private final UserLessonProgressRepository progressRepository;
    private final LessonRepository lessonRepository;
    private final UserRepository userRepository;

    public ProgressService(UserLessonProgressRepository progressRepository, LessonRepository lessonRepository,
            UserRepository userRepository) {
        this.progressRepository = progressRepository;
        this.lessonRepository = lessonRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public void enroll(UUID userId, UUID lessonId) {
        java.util.Objects.requireNonNull(userId, "userId");
        java.util.Objects.requireNonNull(lessonId, "lessonId");
        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new ResourceNotFoundException("Lesson not found"));

        progressRepository.findByUserIdAndLessonId(user.getId(), lesson.getId())
                .ifPresent(progress -> {
                    throw new IllegalArgumentException("Already enrolled");
                });

        UserLessonProgress progress = new UserLessonProgress();
        progress.setUser(user);
        progress.setLesson(lesson);
        progress.setStatus(ProgressStatus.IN_PROGRESS);
        progress.setStartedAt(Instant.now());
        progressRepository.save(progress);
    }

    @Transactional
    public UserLessonProgress update(UUID userId, UUID lessonId, ProgressUpdateRequest request) {
        java.util.Objects.requireNonNull(userId, "userId");
        java.util.Objects.requireNonNull(lessonId, "lessonId");
        UserLessonProgress progress = progressRepository.findByUserIdAndLessonId(userId, lessonId)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment not found"));

        if (request.getStatus() != null) {
            progress.setStatus(request.getStatus());
            if (request.getStatus() == ProgressStatus.COMPLETED) {
                progress.setCompletedAt(Instant.now());
                progress.setProgressPercentage(100);
            }
        }

        if (request.getProgressPercentage() != null) {
            progress.setProgressPercentage(request.getProgressPercentage());
        }
        if (request.getCurrentConceptIndex() != null) {
            progress.setCurrentConceptIndex(request.getCurrentConceptIndex());
        }
        if (request.getScore() != null) {
            progress.setScore(request.getScore());
        }

        return progress;
    }
}

