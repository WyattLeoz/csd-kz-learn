export interface User {
  id: string;
  email: string;
  username: string;
  role: 'LEARNER' | 'CONTRIBUTOR' | 'MODERATOR' | 'ADMIN';
}

export interface AuthResponse {
  token: string;
  user: User;
}

export interface ApiResponse<T> {
  success: boolean;
  data: T;
  message?: string;
}

export interface Lesson {
  id: string;
  title: string;
  description: string;
  objectives?: string[];
  concepts?: Concept[];
  createdAt: string;
  updatedAt?: string;
  createdBy?: User;
  status?: 'DRAFT' | 'PUBLISHED' | 'ARCHIVED';
}

export interface Concept {
  id: string;
  title: string;
  description: string;
  content: string;
  createdBy?: User;
  createdAt: string;
  updatedAt?: string;
  status?: 'PENDING' | 'APPROVED' | 'REJECTED';
}

export interface Achievement {
  id: string;
  name: string;
  description: string;
  criteria: string;
  icon?: string;
}

export interface UserAchievement {
  id: string;
  achievement: Achievement;
  unlockedAt: string;
}

export interface Quiz {
  id: string;
  lessonId: string;
  questions: Question[];
}

export interface Question {
  id: string;
  questionText: string;
  options: string[];
  correctAnswer: number;
}

export interface QuizAttempt {
  id?: string;
  score: number;
  answers?: number[];
  completedAt?: string;
}

export interface Progress {
  id: string;
  lessonId: string;
  userId: string;
  progressPercentage: number;
  completedAt?: string;
  enrolledAt: string;
}