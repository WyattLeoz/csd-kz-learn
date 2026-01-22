import React, { useState } from 'react';
import { Layout } from '@/components/layout/Layout';
import { Card } from '@/components/common/Card';
import { Button } from '@/components/common/Button';
import { Input } from '@/components/common/Input';
import { Textarea } from '@/components/common/Textarea';
import { conceptService } from '@/services/conceptService';
import { lessonService } from '@/services/lessonService';
import { PlusCircle, Lightbulb, BookOpen } from 'lucide-react';

export const ContributePage: React.FC = () => {
  const [activeTab, setActiveTab] = useState<'concept' | 'lesson'>('concept');

  return (
    <Layout>
      <div className="space-y-8">
        <div>
          <h1 className="text-4xl font-bold text-gray-900 mb-2">Contribute Content</h1>
          <p className="text-lg text-gray-600">Share your knowledge with the community</p>
        </div>

        <div className="flex gap-4 border-b-2 border-gray-200">
          <button
            onClick={() => setActiveTab('concept')}
            className={`px-6 py-3 font-semibold transition-all flex items-center gap-2 ${
              activeTab === 'concept'
                ? 'text-indigo-600 border-b-4 border-indigo-600 -mb-0.5'
                : 'text-gray-600 hover:text-gray-900'
            }`}
          >
            <Lightbulb className="w-5 h-5" />
            Create Concept
          </button>
          <button
            onClick={() => setActiveTab('lesson')}
            className={`px-6 py-3 font-semibold transition-all flex items-center gap-2 ${
              activeTab === 'lesson'
                ? 'text-indigo-600 border-b-4 border-indigo-600 -mb-0.5'
                : 'text-gray-600 hover:text-gray-900'
            }`}
          >
            <BookOpen className="w-5 h-5" />
            Create Lesson
          </button>
        </div>

        {activeTab === 'concept' ? <ConceptForm /> : <LessonForm />}
      </div>
    </Layout>
  );
};

const ConceptForm: React.FC = () => {
  const [title, setTitle] = useState('');
  const [description, setDescription] = useState('');
  const [content, setContent] = useState('');
  const [loading, setLoading] = useState(false);
  const [success, setSuccess] = useState('');
  const [error, setError] = useState('');

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    setLoading(true);
    setError('');
    setSuccess('');

    try {
      await conceptService.create({ title, description, content });
      setSuccess('Concept created successfully and submitted for review!');
      setTitle('');
      setDescription('');
      setContent('');
    } catch (err: any) {
      setError(err.response?.data?.message || 'Failed to create concept');
    } finally {
      setLoading(false);
    }
  };

  return (
    <Card className="bg-gradient-to-br from-indigo-50 to-purple-50">
      <form onSubmit={handleSubmit} className="space-y-6">
        {success && (
          <div className="bg-green-50 border-l-4 border-green-500 text-green-700 px-6 py-4 rounded-lg">
            <p className="font-medium">Success!</p>
            <p className="text-sm">{success}</p>
          </div>
        )}
        {error && (
          <div className="bg-red-50 border-l-4 border-red-500 text-red-700 px-6 py-4 rounded-lg">
            <p className="font-medium">Error</p>
            <p className="text-sm">{error}</p>
          </div>
        )}

        <Input
          label="Concept Title"
          placeholder="e.g., Understanding Gen-Alpha Slang: 'Rizz'"
          value={title}
          onChange={(e) => setTitle(e.target.value)}
          required
          fullWidth
        />

        <Textarea
          label="Brief Description"
          placeholder="A short summary of what this concept covers (2-3 sentences)"
          value={description}
          onChange={(e) => setDescription(e.target.value)}
          required
          fullWidth
          rows={3}
        />

        <Textarea
          label="Detailed Content"
          placeholder="Provide a comprehensive explanation of the concept, including examples, context, and usage..."
          value={content}
          onChange={(e) => setContent(e.target.value)}
          required
          fullWidth
          rows={12}
        />

        <Button type="submit" disabled={loading} size="lg">
          <PlusCircle className="w-5 h-5 mr-2" />
          {loading ? 'Submitting...' : 'Submit Concept for Review'}
        </Button>
      </form>
    </Card>
  );
};

const LessonForm: React.FC = () => {
  const [title, setTitle] = useState('');
  const [description, setDescription] = useState('');
  const [objectives, setObjectives] = useState(['']);
  const [loading, setLoading] = useState(false);
  const [success, setSuccess] = useState('');
  const [error, setError] = useState('');

  const handleAddObjective = () => {
    setObjectives([...objectives, '']);
  };

  const handleObjectiveChange = (index: number, value: string) => {
    const newObjectives = [...objectives];
    newObjectives[index] = value;
    setObjectives(newObjectives);
  };

  const handleRemoveObjective = (index: number) => {
    if (objectives.length > 1) {
      const newObjectives = objectives.filter((_, i) => i !== index);
      setObjectives(newObjectives);
    }
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    setLoading(true);
    setError('');
    setSuccess('');

    const filteredObjectives = objectives.filter((obj) => obj.trim() !== '');

    if (filteredObjectives.length === 0) {
      setError('Please add at least one learning objective');
      setLoading(false);
      return;
    }

    try {
      await lessonService.create({
        title,
        description,
        objectives: filteredObjectives,
      });
      setSuccess('Lesson created successfully and submitted for review!');
      setTitle('');
      setDescription('');
      setObjectives(['']);
    } catch (err: any) {
      setError(err.response?.data?.message || 'Failed to create lesson');
    } finally {
      setLoading(false);
    }
  };

  return (
    <Card className="bg-gradient-to-br from-indigo-50 to-purple-50">
      <form onSubmit={handleSubmit} className="space-y-6">
        {success && (
          <div className="bg-green-50 border-l-4 border-green-500 text-green-700 px-6 py-4 rounded-lg">
            <p className="font-medium">Success!</p>
            <p className="text-sm">{success}</p>
          </div>
        )}
        {error && (
          <div className="bg-red-50 border-l-4 border-red-500 text-red-700 px-6 py-4 rounded-lg">
            <p className="font-medium">Error</p>
            <p className="text-sm">{error}</p>
          </div>
        )}

        <Input
          label="Lesson Title"
          placeholder="e.g., Introduction to Gen-Alpha Culture"
          value={title}
          onChange={(e) => setTitle(e.target.value)}
          required
          fullWidth
        />

        <Textarea
          label="Lesson Description"
          placeholder="What will learners gain from this lesson? Describe the overall scope and value..."
          value={description}
          onChange={(e) => setDescription(e.target.value)}
          required
          fullWidth
          rows={4}
        />

        <div>
          <label className="block text-sm font-medium text-gray-700 mb-3">
            Learning Objectives <span className="text-red-500">*</span>
          </label>
          <div className="space-y-3">
            {objectives.map((objective, index) => (
              <div key={index} className="flex gap-3">
                <Input
                  placeholder={`Learning objective ${index + 1}`}
                  value={objective}
                  onChange={(e) => handleObjectiveChange(index, e.target.value)}
                  fullWidth
                />
                {objectives.length > 1 && (
                  <Button
                    type="button"
                    variant="danger"
                    onClick={() => handleRemoveObjective(index)}
                  >
                    Remove
                  </Button>
                )}
              </div>
            ))}
          </div>
          <Button
            type="button"
            variant="secondary"
            size="sm"
            onClick={handleAddObjective}
            className="mt-3"
          >
            <PlusCircle className="w-4 h-4 mr-2" />
            Add Another Objective
          </Button>
        </div>

        <Button type="submit" disabled={loading} size="lg">
          <PlusCircle className="w-5 h-5 mr-2" />
          {loading ? 'Submitting...' : 'Submit Lesson for Review'}
        </Button>
      </form>
    </Card>
  );
};