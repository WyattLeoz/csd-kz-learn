import api from './api';
import { Concept, ApiResponse } from '@/types';

export const conceptService = {
  async getAll(): Promise<Concept[]> {
    const response = await api.get<ApiResponse<Concept[]>>('/concepts');
    return response.data.data;
  },

  async getById(id: string): Promise<Concept> {
    const response = await api.get<ApiResponse<Concept>>(`/concepts/${id}`);
    return response.data.data;
  },

  async create(data: { title: string; description: string; content: string }): Promise<Concept> {
    const response = await api.post<ApiResponse<Concept>>('/concepts', data);
    return response.data.data;
  },

  async update(id: string, data: { title: string; description: string; content: string }): Promise<Concept> {
    const response = await api.put<ApiResponse<Concept>>(`/concepts/${id}`, data);
    return response.data.data;
  },

  async submit(id: string): Promise<Concept> {
    const response = await api.post<ApiResponse<Concept>>(`/concepts/${id}/submit`);
    return response.data.data;
  },

  async approve(id: string): Promise<Concept> {
    const response = await api.post<ApiResponse<Concept>>(`/concepts/${id}/approve`);
    return response.data.data;
  },

  async reject(id: string): Promise<Concept> {
    const response = await api.post<ApiResponse<Concept>>(`/concepts/${id}/reject`);
    return response.data.data;
  },
};