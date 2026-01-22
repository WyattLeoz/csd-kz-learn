import api from './api';
import { Achievement, UserAchievement, ApiResponse } from '@/types';

export const achievementService = {
  async getAll(): Promise<Achievement[]> {
    const response = await api.get<ApiResponse<Achievement[]>>('/achievements');
    return response.data.data;
  },

  async getMyAchievements(): Promise<UserAchievement[]> {
    const response = await api.get<ApiResponse<UserAchievement[]>>('/achievements/my');
    return response.data.data;
  },
};