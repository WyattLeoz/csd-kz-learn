import React, { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import { Layout } from '@/components/layout/Layout';
import { Card } from '@/components/common/Card';
import { Loader } from '@/components/common/Loader';
import { lessonService } from '@/services/lessonService';
import { Lesson } from '@/types';
import { BookOpen, Clock, Target } from 'lucide-react';

export const LessonsPage: React.FC = () => {
  const [lessons, setLessons] = useState<Lesson[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  useEffect(() => {
    loadLessons();
  }, []);

  const loadLessons = async () => {
    try {
      const data = await lessonService.getAll();
      setLessons(data);
    } catch (err: any) {
      setError(err.response?.data?.message || 'Failed to load lessons');
    } finally {
      setLoading(false);
    }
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

  return (
    <Layout>
      <div className="space-y-8">
        <div>
          <h1 className="text-4xl font-bold text-gray-900 mb-2">Published Lessons</h1>
          <p className="text-lg text-gray-600">Explore our curated collection of Gen-Alpha culture lessons</p>
        </div>

        {lessons.length === 0 ? (
          <Card className="text-center py-16">
            <BookOpen className="w-16 h-16 text-gray-400 mx-auto mb-4" />
            <p className="text-xl text-gray-600 font-medium">No published lessons yet</p>
            <p className="text-gray-500 mt-2">Check back soon for new content!</p>
          </Card>
        ) : (
          <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-6">
            {lessons.map((lesson) => (
              <Link key={lesson.id} to={`/lessons/${lesson.id}`}>
                <Card className="h-full hover:shadow-xl transform hover:-translate-y-1 transition-all cursor-pointer border-l-4 border-indigo-500">
                  <div className="flex items-start gap-3 mb-4">
                    <div className="bg-indigo-100 p-2 rounded-lg">
                      <BookOpen className="w-6 h-6 text-indigo-600" />
                    </div>
                    <h3 className="text-xl font-bold text-gray-900 flex-1">
                      {lesson.title}
                    </h3>
                  </div>
                  
                  <p className="text-gray-600 mb-4 line-clamp-3 leading-relaxed">
                    {lesson.description}
                  </p>
                  
                  <div className="flex items-center gap-4 text-sm text-gray-500 mb-4">
                    <span className="flex items-center gap-1">
                      <BookOpen className="w-4 h-4" />
                      {lesson.concepts?.length || 0} concepts
                    </span>
                    <span className="flex items-center gap-1">
                      <Clock className="w-4 h-4" />
                      {new Date(lesson.createdAt).toLocaleDateString()}
                    </span>
                  </div>
                  
                  {lesson.objectives && lesson.objectives.length > 0 && (
                    <div className="pt-4 border-t border-gray-200">
                      <p className="text-sm font-semibold text-gray-700 mb-2 flex items-center gap-1">
                        <Target className="w-4 h-4 text-indigo-600" />
                        Learning Objectives:
                      </p>
                      <ul className="text-sm text-gray-600 space-y-1">
                        {lesson.objectives.slice(0, 2).map((obj, idx) => (
                          <li key={idx} className="flex items-start gap-2">
                            <span className="text-indigo-600 font-bold">•</span>
                            <span className="line-clamp-1">{obj}</span>
                          </li>
                        ))}
                        {lesson.objectives.length > 2 && (
                          <li className="text-indigo-600 font-medium text-xs">
                            +{lesson.objectives.length - 2} more
                          </li>
                        )}
                      </ul>
                    </div>
                  )}
                </Card>
              </Link>
            ))}
          </div>
        )}
      </div>
    </Layout>
  );
};