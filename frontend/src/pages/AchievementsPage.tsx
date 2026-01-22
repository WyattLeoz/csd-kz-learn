import React, { useState, useEffect } from 'react';
import { Layout } from '@/components/layout/Layout';
import { Card } from '@/components/common/Card';
import { Loader } from '@/components/common/Loader';
import { achievementService } from '@/services/achievementService';
import { Achievement, UserAchievement } from '@/types';
import { Award, Lock, Trophy } from 'lucide-react';

export const AchievementsPage: React.FC = () => {
  const [allAchievements, setAllAchievements] = useState<Achievement[]>([]);
  const [userAchievements, setUserAchievements] = useState<UserAchievement[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  useEffect(() => {
    loadAchievements();
  }, []);

  const loadAchievements = async () => {
    try {
      const [all, user] = await Promise.all([
        achievementService.getAll(),
        achievementService.getMyAchievements(),
      ]);
      setAllAchievements(all);
      setUserAchievements(user);
    } catch (err: any) {
      setError(err.response?.data?.message || 'Failed to load achievements');
    } finally {
      setLoading(false);
    }
  };

  const isUnlocked = (achievementId: string) => {
    return userAchievements.some((ua) => ua.achievement.id === achievementId);
  };

  if (loading) return <Layout><Loader /></Layout>;

  if (error) {
    return (
      <Layout>
        <div className="bg-red-50 border-l-4 border-red-500 text-red-700 px-6 py-4 rounded-lg">
          <p className="font-medium">Error</p>
          <p className="text-sm">{error}</p>
        </div>
      </Layout>
    );
  }

  const unlockedCount = userAchievements.length;
  const totalCount = allAchievements.length;
  const progressPercentage = totalCount > 0 ? (unlockedCount / totalCount) * 100 : 0;

  return (
    <Layout>
      <div className="space-y-8">
        <div>
          <h1 className="text-4xl font-bold text-gray-900 mb-3">Achievements</h1>
          <p className="text-lg text-gray-600">
            You've unlocked {unlockedCount} of {totalCount} achievements
          </p>
          <div className="mt-4 bg-gray-200 rounded-full h-3 overflow-hidden">
            <div
              className="bg-gradient-to-r from-indigo-600 to-purple-600 h-full transition-all duration-500"
              style={{ width: `${progressPercentage}%` }}
            ></div>
          </div>
        </div>

        <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-6">
          {allAchievements.map((achievement) => {
            const unlocked = isUnlocked(achievement.id);
            const userAchievement = userAchievements.find(
              (ua) => ua.achievement.id === achievement.id
            );

            return (
              <Card
                key={achievement.id}
                className={`transition-all ${
                  unlocked
                    ? 'border-l-4 border-yellow-500 shadow-lg'
                    : 'opacity-60 grayscale'
                }`}
              >
                <div className="flex items-start gap-4">
                  <div className="text-5xl">
                    {achievement.icon || '🏆'}
                  </div>
                  <div className="flex-1">
                    <div className="flex items-center gap-2 mb-2">
                      <h3 className="text-xl font-bold text-gray-900">
                        {achievement.name}
                      </h3>
                      {unlocked ? (
                        <Award className="w-5 h-5 text-yellow-500" />
                      ) : (
                        <Lock className="w-5 h-5 text-gray-400" />
                      )}
                    </div>
                    <p className="text-gray-600 text-sm mb-3 leading-relaxed">
                      {achievement.description}
                    </p>
                    <p className="text-xs text-gray-500 bg-gray-100 px-3 py-1 rounded-full inline-block">
                      {achievement.criteria}
                    </p>
                    {unlocked && userAchievement && (
                      <p className="text-xs text-indigo-600 font-semibold mt-3">
                        Unlocked {new Date(userAchievement.unlockedAt).toLocaleDateString()}
                      </p>
                    )}
                  </div>
                </div>
              </Card>
            );
          })}
        </div>

        {allAchievements.length === 0 && (
          <Card className="text-center py-16">
            <Trophy className="w-16 h-16 text-gray-400 mx-auto mb-4" />
            <p className="text-xl text-gray-600 font-medium">No achievements available yet</p>
            <p className="text-gray-500 mt-2">Check back soon for new challenges!</p>
          </Card>
        )}
      </div>
    </Layout>
  );
};