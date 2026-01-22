import api from './api';
import { Lesson, ApiResponse } from '@/types';

export const lessonService = {
  async getAll(): Promise<Lesson[]> {
    const response = await api.get<ApiResponse<Lesson[]>>('/lessons');
    return response.data.data;
  },

  async getById(id: string): Promise<Lesson> {
    const response = await api.get<ApiResponse<Lesson>>(`/lessons/${id}`);
    return response.data.data;
  },

  async create(data: Partial<Lesson>): Promise<Lesson> {
    const response = await api.post<ApiResponse<Lesson>>('/lessons', data);
    return response.data.data;
  },

  async update(id: string, data: Partial<Lesson>): Promise<Lesson> {
    const response = await api.put<ApiResponse<Lesson>>(`/lessons/${id}`, data);
    return response.data.data;
  },

  async delete(id: string): Promise<void> {
    await api.delete(`/lessons/${id}`);
  },
};