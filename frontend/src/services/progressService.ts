import api from './api';
import { Progress, ApiResponse } from '@/types';

export const progressService = {
  async enroll(lessonId: string): Promise<Progress> {
    const response = await api.post<ApiResponse<Progress>>(`/progress/enroll/${lessonId}`);
    return response.data.data;
  },

  async updateProgress(lessonId: string, progressPercentage: number): Promise<Progress> {
    const response = await api.put<ApiResponse<Progress>>(`/progress/${lessonId}`, {
      progressPercentage,
    });
    return response.data.data;
  },

  async getMyProgress(): Promise<Progress[]> {
    const response = await api.get<ApiResponse<Progress[]>>('/progress/my');
    return response.data.data;
  },
};