package com.genalpha.learningplatform.service;

import java.util.Map;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.genalpha.learningplatform.dto.quiz.QuizAttemptRequest;
import com.genalpha.learningplatform.dto.quiz.QuizAttemptResponse;
import com.genalpha.learningplatform.exception.ResourceNotFoundException;
import com.genalpha.learningplatform.model.Quiz;
import com.genalpha.learningplatform.model.QuizAttempt;
import com.genalpha.learningplatform.model.QuizQuestion;
import com.genalpha.learningplatform.model.User;
import com.genalpha.learningplatform.repository.QuizAttemptRepository;
import com.genalpha.learningplatform.repository.QuizQuestionRepository;
import com.genalpha.learningplatform.repository.QuizRepository;
import com.genalpha.learningplatform.repository.UserRepository;

@Service
public class QuizAttemptService {

    private final QuizAttemptRepository attemptRepository;
    private final QuizRepository quizRepository;
    private final QuizQuestionRepository questionRepository;
    private final UserRepository userRepository;
    private final ObjectMapper objectMapper;

    public QuizAttemptService(QuizAttemptRepository attemptRepository,
            QuizRepository quizRepository,
            QuizQuestionRepository questionRepository,
            UserRepository userRepository,
            ObjectMapper objectMapper) {
        this.attemptRepository = attemptRepository;
        this.quizRepository = quizRepository;
        this.questionRepository = questionRepository;
        this.userRepository = userRepository;
        this.objectMapper = objectMapper;
    }

    @Transactional
    public QuizAttemptResponse attempt(UUID userId, UUID lessonId, QuizAttemptRequest request) {
        User user = userRepository.findById(java.util.Objects.requireNonNull(userId, "userId"))
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Quiz quiz = quizRepository.findByLessonId(java.util.Objects.requireNonNull(lessonId, "lessonId"))
                .orElseThrow(() -> new ResourceNotFoundException("Quiz not found for lesson"));

        Map<UUID, String> answers = request.getAnswers();
        int correct = 0;

        for (QuizQuestion question : questionRepository.findByQuizId(quiz.getId())) {
            String submitted = answers.get(question.getId());
            if (submitted != null && submitted.equalsIgnoreCase(question.getCorrectAnswer())) {
                correct += question.getPoints() != null ? question.getPoints() : 1;
            }
        }

        int score = correct;
        boolean passed = score >= (quiz.getPassingScore() != null ? quiz.getPassingScore() : 70);

        QuizAttempt attempt = new QuizAttempt();
        attempt.setUser(user);
        attempt.setQuiz(quiz);
        attempt.setScore(score);
        attempt.setPassed(passed);
        attempt.setAnswers(writeAnswers(answers));
        attemptRepository.save(attempt);

        return new QuizAttemptResponse(score, passed);
    }

    @Transactional(readOnly = true)
    public QuizAttemptResponse latest(UUID userId, UUID lessonId) {
        Quiz quiz = quizRepository.findByLessonId(lessonId)
                .orElseThrow(() -> new ResourceNotFoundException("Quiz not found for lesson"));
        return attemptRepository.findTopByUserIdAndQuizIdOrderByCompletedAtDesc(userId, quiz.getId())
                .map(a -> new QuizAttemptResponse(a.getScore(), a.getPassed()))
                .orElseThrow(() -> new ResourceNotFoundException("No attempts found"));
    }

    private String writeAnswers(Map<UUID, String> answers) {
        try {
            return objectMapper.writeValueAsString(answers);
        } catch (JsonProcessingException e) {
            throw new IllegalArgumentException("Invalid answers payload", e);
        }
    }
}

