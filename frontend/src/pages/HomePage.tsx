import React from 'react';
import { Link } from 'react-router-dom';
import { Layout } from '@/components/layout/Layout';
import { Card } from '@/components/common/Card';
import { Button } from '@/components/common/Button';
import { useAuth } from '@/contexts/AuthContext';
import { BookOpen, Target, Award, Users } from 'lucide-react';

export const HomePage: React.FC = () => {
  const { isAuthenticated } = useAuth();

  return (
    <Layout>
      <div className="space-y-16">
        {/* Hero Section */}
        <div className="text-center space-y-6 py-12">
          <h1 className="text-5xl md:text-6xl font-bold text-gray-900 leading-tight">
            Welcome to <span className="text-indigo-600">Gen-Alpha Learning</span>
          </h1>
          <p className="text-xl md:text-2xl text-gray-600 max-w-3xl mx-auto leading-relaxed">
            Understand and engage with Gen-Alpha culture through curated, high-quality learning content
          </p>
          {!isAuthenticated && (
            <div className="flex flex-col sm:flex-row gap-4 justify-center mt-8">
              <Link to="/register">
                <Button size="lg" className="w-full sm:w-auto">
                  Get Started
                </Button>
              </Link>
              <Link to="/lessons">
                <Button variant="secondary" size="lg" className="w-full sm:w-auto">
                  Browse Lessons
                </Button>
              </Link>
            </div>
          )}
        </div>

        {/* Features Grid */}
        <div className="grid md:grid-cols-2 lg:grid-cols-4 gap-6">
          <Card className="text-center hover:shadow-xl transform hover:-translate-y-1 transition-all">
            <div className="bg-indigo-100 w-16 h-16 rounded-full flex items-center justify-center mx-auto mb-4">
              <BookOpen className="w-8 h-8 text-indigo-600" />
            </div>
            <h3 className="text-lg font-bold mb-3 text-gray-900">Curated Content</h3>
            <p className="text-gray-600 leading-relaxed">
              High-quality lessons and concepts reviewed by our community
            </p>
          </Card>

          <Card className="text-center hover:shadow-xl transform hover:-translate-y-1 transition-all">
            <div className="bg-purple-100 w-16 h-16 rounded-full flex items-center justify-center mx-auto mb-4">
              <Target className="w-8 h-8 text-purple-600" />
            </div>
            <h3 className="text-lg font-bold mb-3 text-gray-900">Clear Objectives</h3>
            <p className="text-gray-600 leading-relaxed">
              Every lesson has defined learning goals and outcomes
            </p>
          </Card>

          <Card className="text-center hover:shadow-xl transform hover:-translate-y-1 transition-all">
            <div className="bg-green-100 w-16 h-16 rounded-full flex items-center justify-center mx-auto mb-4">
              <Award className="w-8 h-8 text-green-600" />
            </div>
            <h3 className="text-lg font-bold mb-3 text-gray-900">Track Progress</h3>
            <p className="text-gray-600 leading-relaxed">
              Earn achievements and track your learning journey
            </p>
          </Card>

          <Card className="text-center hover:shadow-xl transform hover:-translate-y-1 transition-all">
            <div className="bg-orange-100 w-16 h-16 rounded-full flex items-center justify-center mx-auto mb-4">
              <Users className="w-8 h-8 text-orange-600" />
            </div>
            <h3 className="text-lg font-bold mb-3 text-gray-900">Community Driven</h3>
            <p className="text-gray-600 leading-relaxed">
              Contributors and moderators ensure quality content
            </p>
          </Card>
        </div>

        {/* How It Works */}
        <Card className="bg-gradient-to-r from-indigo-50 to-purple-50">
          <h2 className="text-3xl font-bold mb-8 text-center text-gray-900">How It Works</h2>
          <div className="grid md:grid-cols-2 gap-6">
            <div className="flex gap-4">
              <div className="flex-shrink-0 w-12 h-12 bg-indigo-600 text-white rounded-full flex items-center justify-center font-bold text-lg shadow-md">
                1
              </div>
              <div>
                <h3 className="font-bold text-lg mb-2 text-gray-900">Explore Lessons</h3>
                <p className="text-gray-700 leading-relaxed">
                  Browse our curated collection of Gen-Alpha culture lessons
                </p>
              </div>
            </div>
            <div className="flex gap-4">
              <div className="flex-shrink-0 w-12 h-12 bg-purple-600 text-white rounded-full flex items-center justify-center font-bold text-lg shadow-md">
                2
              </div>
              <div>
                <h3 className="font-bold text-lg mb-2 text-gray-900">Learn Concepts</h3>
                <p className="text-gray-700 leading-relaxed">
                  Each lesson contains multiple concepts to master
                </p>
              </div>
            </div>
            <div className="flex gap-4">
              <div className="flex-shrink-0 w-12 h-12 bg-green-600 text-white rounded-full flex items-center justify-center font-bold text-lg shadow-md">
                3
              </div>
              <div>
                <h3 className="font-bold text-lg mb-2 text-gray-900">Take Quizzes</h3>
                <p className="text-gray-700 leading-relaxed">
                  Test your knowledge and complete lessons
                </p>
              </div>
            </div>
            <div className="flex gap-4">
              <div className="flex-shrink-0 w-12 h-12 bg-orange-600 text-white rounded-full flex items-center justify-center font-bold text-lg shadow-md">
                4
              </div>
              <div>
                <h3 className="font-bold text-lg mb-2 text-gray-900">Earn Achievements</h3>
                <p className="text-gray-700 leading-relaxed">
                  Unlock badges and track your progress
                </p>
              </div>
            </div>
          </div>
        </Card>
      </div>
    </Layout>
  );
};