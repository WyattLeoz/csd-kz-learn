import React, { useState, useEffect } from 'react';
import { Layout } from '@/components/layout/Layout';
import { Card } from '@/components/common/Card';
import { Loader } from '@/components/common/Loader';
import { conceptService } from '@/services/conceptService';
import { Concept } from '@/types';
import { Lightbulb, User, Calendar } from 'lucide-react';

export const ConceptsPage: React.FC = () => {
  const [concepts, setConcepts] = useState<Concept[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [selectedConcept, setSelectedConcept] = useState<Concept | null>(null);

  useEffect(() => {
    loadConcepts();
  }, []);

  const loadConcepts = async () => {
    try {
      const data = await conceptService.getAll();
      setConcepts(data);
    } catch (err: any) {
      setError(err.response?.data?.message || 'Failed to load concepts');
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
          <h1 className="text-4xl font-bold text-gray-900 mb-2">Approved Concepts</h1>
          <p className="text-lg text-gray-600">Explore community-curated concepts about Gen-Alpha culture</p>
        </div>

        {concepts.length === 0 ? (
          <Card className="text-center py-16">
            <Lightbulb className="w-16 h-16 text-gray-400 mx-auto mb-4" />
            <p className="text-xl text-gray-600 font-medium">No approved concepts yet</p>
            <p className="text-gray-500 mt-2">Check back soon!</p>
          </Card>
        ) : (
          <div className="grid md:grid-cols-2 gap-8">
            <div className="space-y-4">
              {concepts.map((concept) => (
                <Card
                  key={concept.id}
                  className={`cursor-pointer transition-all ${
                    selectedConcept?.id === concept.id
                      ? 'border-l-4 border-indigo-600 shadow-xl'
                      : 'hover:shadow-lg hover:border-l-4 hover:border-indigo-300'
                  }`}
                  onClick={() => setSelectedConcept(concept)}
                >
                  <div className="flex items-start gap-3">
                    <div className="bg-indigo-100 p-2 rounded-lg">
                      <Lightbulb className="w-6 h-6 text-indigo-600" />
                    </div>
                    <div className="flex-1">
                      <h3 className="text-lg font-bold text-gray-900 mb-2">
                        {concept.title}
                      </h3>
                      <p className="text-gray-600 text-sm mb-3 line-clamp-2 leading-relaxed">
                        {concept.description}
                      </p>
                      <div className="flex items-center gap-4 text-xs text-gray-500">
                        <span className="flex items-center gap-1">
                          <User className="w-3 h-3" />
                          {concept.createdBy?.username || 'Unknown'}
                        </span>
                        <span className="flex items-center gap-1">
                          <Calendar className="w-3 h-3" />
                          {new Date(concept.createdAt).toLocaleDateString()}
                        </span>
                      </div>
                    </div>
                  </div>
                </Card>
              ))}
            </div>

            <div className="md:sticky md:top-20 md:self-start">
              {selectedConcept ? (
                <Card className="bg-gradient-to-br from-indigo-50 to-purple-50">
                  <div className="flex items-start gap-3 mb-6">
                    <div className="bg-indigo-600 p-3 rounded-lg">
                      <Lightbulb className="w-8 h-8 text-white" />
                    </div>
                    <div className="flex-1">
                      <h2 className="text-3xl font-bold text-gray-900 mb-3">
                        {selectedConcept.title}
                      </h2>
                      <p className="text-gray-700 italic leading-relaxed">
                        {selectedConcept.description}
                      </p>
                    </div>
                  </div>

                  <div className="prose max-w-none bg-white p-6 rounded-lg shadow-sm">
                    <div className="whitespace-pre-wrap text-gray-700 leading-relaxed">
                      {selectedConcept.content}
                    </div>
                  </div>

                  <div className="mt-6 pt-4 border-t border-gray-200 flex items-center gap-4 text-sm text-gray-600">
                    <span className="flex items-center gap-2">
                      <User className="w-4 h-4" />
                      Created by {selectedConcept.createdBy?.username || 'Unknown'}
                    </span>
                    <span className="flex items-center gap-2">
                      <Calendar className="w-4 h-4" />
                      {new Date(selectedConcept.createdAt).toLocaleDateString()}
                    </span>
                  </div>
                </Card>
              ) : (
                <Card className="text-center py-16">
                  <Lightbulb className="w-16 h-16 text-gray-400 mx-auto mb-4" />
                  <p className="text-lg text-gray-600">Select a concept to view details</p>
                </Card>
              )}
            </div>
          </div>
        )}
      </div>
    </Layout>
  );
};