package com.genalpha.learningplatform.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.genalpha.learningplatform.dto.quiz.QuizQuestionRequest;
import com.genalpha.learningplatform.dto.quiz.QuizRequest;
import com.genalpha.learningplatform.exception.ResourceNotFoundException;
import com.genalpha.learningplatform.model.Lesson;
import com.genalpha.learningplatform.model.Quiz;
import com.genalpha.learningplatform.model.QuizQuestion;
import com.genalpha.learningplatform.repository.LessonRepository;
import com.genalpha.learningplatform.repository.QuizQuestionRepository;
import com.genalpha.learningplatform.repository.QuizRepository;

@Service
public class QuizService {

    private final QuizRepository quizRepository;
    private final QuizQuestionRepository quizQuestionRepository;
    private final LessonRepository lessonRepository;

    public QuizService(QuizRepository quizRepository, QuizQuestionRepository quizQuestionRepository,
            LessonRepository lessonRepository) {
        this.quizRepository = quizRepository;
        this.quizQuestionRepository = quizQuestionRepository;
        this.lessonRepository = lessonRepository;
    }

    @Transactional
    public void createOrReplace(UUID lessonId, QuizRequest request) {
        java.util.Objects.requireNonNull(lessonId, "lessonId");
        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new ResourceNotFoundException("Lesson not found"));

        Quiz quiz = quizRepository.findByLessonId(lessonId).orElseGet(Quiz::new);
        quiz.setLesson(lesson);
        quiz.setTitle(request.getTitle());
        quiz.setDescription(request.getDescription());
        quiz.setPassingScore(request.getPassingScore());
        quiz = quizRepository.save(quiz);

        // Replace questions
        List<QuizQuestion> existing = quizQuestionRepository.findByQuizId(quiz.getId());
        if (existing != null && !existing.isEmpty()) {
            quizQuestionRepository.deleteAll(existing);
        }

        if (request.getQuestions() != null) {
            for (QuizQuestionRequest q : request.getQuestions()) {
                QuizQuestion question = new QuizQuestion();
                question.setQuiz(quiz);
                question.setQuestionText(q.getQuestionText());
                question.setQuestionType(q.getQuestionType());
                question.setOptions(q.getOptions());
                question.setCorrectAnswer(q.getCorrectAnswer());
                question.setExplanation(q.getExplanation());
                question.setPoints(q.getPoints());
                quizQuestionRepository.save(question);
            }
        }
    }

    @Transactional(readOnly = true)
    public Quiz getByLesson(UUID lessonId) {
        java.util.Objects.requireNonNull(lessonId, "lessonId");
        return quizRepository.findByLessonId(lessonId)
                .orElseThrow(() -> new ResourceNotFoundException("Quiz not found for lesson"));
    }
}

