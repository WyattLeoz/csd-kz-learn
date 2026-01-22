import React, { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { Layout } from '@/components/layout/Layout';
import { Card } from '@/components/common/Card';
import { Button } from '@/components/common/Button';
import { Loader } from '@/components/common/Loader';
import { lessonService } from '@/services/lessonService';
import { quizService } from '@/services/quizService';
import { progressService } from '@/services/progressService';
import { useAuth } from '@/contexts/AuthContext';
import { Lesson, Quiz, QuizAttempt } from '@/types';
import { BookOpen, CheckCircle, Target, Lightbulb, Award, XCircle } from 'lucide-react';

export const LessonDetailPage: React.FC = () => {
  const { id } = useParams<{ id: string }>();
  const { isAuthenticated } = useAuth();
  const navigate = useNavigate();
  const [lesson, setLesson] = useState<Lesson | null>(null);
  const [quiz, setQuiz] = useState<Quiz | null>(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [enrolling, setEnrolling] = useState(false);
  const [selectedAnswers, setSelectedAnswers] = useState<number[]>([]);
  const [quizResult, setQuizResult] = useState<QuizAttempt | null>(null);
  const [showQuiz, setShowQuiz] = useState(false);

  useEffect(() => {
    loadLesson();
  }, [id]);

  const loadLesson = async () => {
    if (!id) return;

    try {
      const lessonData = await lessonService.getById(id);
      setLesson(lessonData);

      try {
        const quizData = await quizService.getByLesson(id);
        setQuiz(quizData);
        setSelectedAnswers(new Array(quizData.questions.length).fill(-1));
      } catch (quizErr) {
        console.log('No quiz available for this lesson');
      }
    } catch (err: any) {
      setError(err.response?.data?.message || 'Failed to load lesson');
    } finally {
      setLoading(false);
    }
  };

  const handleEnroll = async () => {
    if (!id || !isAuthenticated) {
      navigate('/login');
      return;
    }

    setEnrolling(true);
    try {
      await progressService.enroll(id);
      alert('Successfully enrolled in lesson!');
    } catch (err: any) {
      alert(err.response?.data?.message || 'Failed to enroll');
    } finally {
      setEnrolling(false);
    }
  };

  const handleSubmitQuiz = async () => {
    if (!id || !quiz) return;

    if (selectedAnswers.includes(-1)) {
      alert('Please answer all questions');
      return;
    }

    try {
      const result = await quizService.submitAttempt(id, selectedAnswers);
      setQuizResult(result);

      if (result.score >= 70) {
        await progressService.updateProgress(id, 100);
      }
    } catch (err: any) {
      alert(err.response?.data?.message || 'Failed to submit quiz');
    }
  };

  if (loading) return <Layout><Loader /></Layout>;

  if (error || !lesson) {
    return (
      <Layout>
        <div className="bg-red-50 border-l-4 border-red-500 text-red-700 px-6 py-4 rounded-lg">
          <p className="font-medium">Error</p>
          <p className="text-sm">{error || 'Lesson not found'}</p>
        </div>
      </Layout>
    );
  }

  return (
    <Layout>
      <div className="space-y-8">
        {/* Lesson Header */}
        <Card className="bg-gradient-to-r from-indigo-50 to-purple-50 border-l-4 border-indigo-600">
          <div className="flex items-start gap-4 mb-6">
            <div className="bg-indigo-600 p-3 rounded-lg">
              <BookOpen className="w-8 h-8 text-white" />
            </div>
            <div className="flex-1">
              <h1 className="text-4xl font-bold text-gray-900 mb-3">
                {lesson.title}
              </h1>
              <p className="text-lg text-gray-700 leading-relaxed">{lesson.description}</p>
            </div>
          </div>

          {isAuthenticated && (
            <Button onClick={handleEnroll} disabled={enrolling} size="lg">
              {enrolling ? 'Enrolling...' : 'Enroll in Lesson'}
            </Button>
          )}
        </Card>

        {/* Learning Objectives */}
        {lesson.objectives && lesson.objectives.length > 0 && (
          <Card>
            <h2 className="text-2xl font-bold mb-4 flex items-center gap-2">
              <Target className="w-6 h-6 text-indigo-600" />
              Learning Objectives
            </h2>
            <ul className="space-y-3">
              {lesson.objectives.map((objective, idx) => (
                <li key={idx} className="flex items-start gap-3 bg-green-50 p-3 rounded-lg">
                  <CheckCircle className="w-5 h-5 text-green-600 flex-shrink-0 mt-0.5" />
                  <span className="text-gray-800 leading-relaxed">{objective}</span>
                </li>
              ))}
            </ul>
          </Card>
        )}

        {/* Concepts */}
        <Card>
          <h2 className="text-2xl font-bold mb-6 flex items-center gap-2">
            <Lightbulb className="w-6 h-6 text-indigo-600" />
            Concepts
          </h2>
          {lesson.concepts && lesson.concepts.length > 0 ? (
            <div className="space-y-6">
              {lesson.concepts.map((concept, idx) => (
                <div key={concept.id} className="border-l-4 border-indigo-500 pl-6 py-2">
                  <h3 className="font-bold text-xl mb-3 text-gray-900">
                    {idx + 1}. {concept.title}
                  </h3>
                  <p className="text-gray-600 mb-3 italic">{concept.description}</p>
                  <div className="prose max-w-none text-gray-700 leading-relaxed whitespace-pre-wrap">
                    {concept.content}
                  </div>
                </div>
              ))}
            </div>
          ) : (
            <div className="text-center py-8 text-gray-500">
              <Lightbulb className="w-12 h-12 mx-auto mb-3 text-gray-400" />
              <p>No concepts added yet</p>
            </div>
          )}
        </Card>

        {/* Quiz Section */}
        {quiz && isAuthenticated && (
          <Card className="bg-gradient-to-r from-purple-50 to-pink-50">
            <h2 className="text-2xl font-bold mb-6 flex items-center gap-2">
              <Award className="w-6 h-6 text-purple-600" />
              Lesson Quiz
            </h2>

            {!showQuiz ? (
              <div className="text-center py-8">
                <p className="text-gray-700 mb-6">Test your knowledge with this lesson quiz</p>
                <Button onClick={() => setShowQuiz(true)} size="lg">
                  Start Quiz
                </Button>
              </div>
            ) : quizResult ? (
              <div className="space-y-6">
                <div
                  className={`p-6 rounded-xl ${
                    quizResult.score >= 70
                      ? 'bg-green-50 border-2 border-green-500'
                      : 'bg-red-50 border-2 border-red-500'
                  }`}
                >
                  <div className="flex items-center gap-3 mb-4">
                    {quizResult.score >= 70 ? (
                      <CheckCircle className="w-12 h-12 text-green-600" />
                    ) : (
                      <XCircle className="w-12 h-12 text-red-600" />
                    )}
                    <div>
                      <h3 className="text-2xl font-bold">
                        Quiz Completed! Score: {quizResult.score}%
                      </h3>
                      <p className="text-gray-700 mt-1">
                        {quizResult.score >= 70
                          ? 'Congratulations! You passed the quiz. 🎉'
                          : 'Keep studying and try again! 📚'}
                      </p>
                    </div>
                  </div>
                </div>
                <Button
                  onClick={() => {
                    setQuizResult(null);
                    setSelectedAnswers(new Array(quiz.questions.length).fill(-1));
                  }}
                  variant="secondary"
                >
                  Retake Quiz
                </Button>
              </div>
            ) : (
              <div className="space-y-8">
                {quiz.questions.map((question, qIdx) => (
                  <div key={question.id} className="bg-white p-6 rounded-lg shadow-sm">
                    <h3 className="font-bold text-lg mb-4">
                      Question {qIdx + 1}: {question.questionText}
                    </h3>
                    <div className="space-y-3">
                      {question.options.map((option, oIdx) => (
                        <label
                          key={oIdx}
                          className={`flex items-center gap-3 p-4 border-2 rounded-lg cursor-pointer transition-all ${
                            selectedAnswers[qIdx] === oIdx
                              ? 'border-indigo-500 bg-indigo-50'
                              : 'border-gray-200 hover:border-indigo-300 hover:bg-gray-50'
                          }`}
                        >
                          <input
                            type="radio"
                            name={`question-${qIdx}`}
                            checked={selectedAnswers[qIdx] === oIdx}
                            onChange={() => {
                              const newAnswers = [...selectedAnswers];
                              newAnswers[qIdx] = oIdx;
                              setSelectedAnswers(newAnswers);
                            }}
                            className="w-5 h-5 text-indigo-600"
                          />
                          <span className="flex-1">{option}</span>
                        </label>
                      ))}
                    </div>
                  </div>
                ))}
                <Button onClick={handleSubmitQuiz} size="lg" fullWidth>
                  Submit Quiz
                </Button>
              </div>
            )}
          </Card>
        )}
      </div>
    </Layout>
  );
};