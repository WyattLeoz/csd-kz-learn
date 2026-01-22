import api from './api';
import { Quiz, QuizAttempt, ApiResponse } from '@/types';

export const quizService = {
  async getByLesson(lessonId: string): Promise<Quiz> {
    const response = await api.get<ApiResponse<Quiz>>(`/quizzes/lesson/${lessonId}`);
    return response.data.data;
  },

  async submitAttempt(lessonId: string, answers: number[]): Promise<QuizAttempt> {
    const response = await api.post<ApiResponse<QuizAttempt>>(`/quizzes/lesson/${lessonId}/attempt`, {
      answers,
    });
    return response.data.data;
  },
};