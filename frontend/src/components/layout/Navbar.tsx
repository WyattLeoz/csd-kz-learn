import React from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '@/contexts/AuthContext';
import { Button } from '@/components/common/Button';
import { BookOpen, User, LogOut, Award, Flag } from 'lucide-react';

export const Navbar: React.FC = () => {
  const { user, logout, isAuthenticated } = useAuth();
  const navigate = useNavigate();

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  return (
    <nav className="bg-white shadow-lg border-b border-gray-200 sticky top-0 z-50">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div className="flex justify-between h-16">
          <div className="flex items-center">
            <Link to="/" className="flex items-center gap-2 text-xl font-bold text-indigo-600 hover:text-indigo-700 transition-colors">
              <BookOpen className="w-7 h-7" />
              <span className="hidden sm:inline">Gen-Alpha Learning</span>
            </Link>
          </div>

          <div className="flex items-center gap-6">
            {isAuthenticated ? (
              <>
                <Link to="/lessons" className="text-gray-700 hover:text-indigo-600 px-3 py-2 font-medium transition-colors">
                  Lessons
                </Link>
                <Link to="/concepts" className="text-gray-700 hover:text-indigo-600 px-3 py-2 font-medium transition-colors">
                  Concepts
                </Link>
                {(user?.role === 'CONTRIBUTOR' || user?.role === 'MODERATOR' || user?.role === 'ADMIN') && (
                  <Link to="/contribute" className="text-gray-700 hover:text-indigo-600 px-3 py-2 font-medium transition-colors">
                    Contribute
                  </Link>
                )}
                {(user?.role === 'MODERATOR' || user?.role === 'ADMIN') && (
                  <Link to="/moderation" className="text-gray-700 hover:text-indigo-600 px-3 py-2 font-medium transition-colors flex items-center gap-1">
                    <Flag className="w-4 h-4" />
                    <span className="hidden md:inline">Moderation</span>
                  </Link>
                )}
                <Link to="/achievements" className="text-gray-700 hover:text-indigo-600 px-3 py-2 font-medium transition-colors flex items-center gap-1">
                  <Award className="w-4 h-4" />
                  <span className="hidden md:inline">Achievements</span>
                </Link>
                <div className="flex items-center gap-3 border-l pl-4">
                  <div className="flex items-center gap-2">
                    <div className="w-8 h-8 bg-indigo-100 rounded-full flex items-center justify-center">
                      <User className="w-5 h-5 text-indigo-600" />
                    </div>
                    <span className="text-sm font-medium text-gray-700 hidden sm:inline">{user?.username}</span>
                  </div>
                  <Button variant="secondary" size="sm" onClick={handleLogout}>
                    <LogOut className="w-4 h-4" />
                  </Button>
                </div>
              </>
            ) : (
              <>
                <Link to="/login">
                  <Button variant="secondary" size="sm">
                    Login
                  </Button>
                </Link>
                <Link to="/register">
                  <Button variant="primary" size="sm">
                    Register
                  </Button>
                </Link>
              </>
            )}
          </div>
        </div>
      </div>
    </nav>
  );
};