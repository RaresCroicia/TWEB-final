import { Link } from 'react-router-dom';

export function Home() {
  const isAuthenticated = !!localStorage.getItem('token');

  return (
    <div className="max-w-4xl mx-auto text-center">
      <h1 className="text-4xl font-bold mb-8">Welcome to the Learning Platform</h1>
      
      {isAuthenticated ? (
        <div className="space-y-6">
          <p className="text-xl text-gray-600">
            Manage your subjects, take quizzes, and track your progress.
          </p>
          <div className="grid grid-cols-1 md:grid-cols-2 gap-6 mt-8">
            <Link
              to="/subjects"
              className="p-6 bg-white rounded-lg shadow-md hover:shadow-lg transition-shadow"
            >
              <h2 className="text-2xl font-semibold mb-2">Browse Subjects</h2>
              <p className="text-gray-600">
                Explore available subjects and enroll in courses that interest you.
              </p>
            </Link>
            <Link
              to="/my-subjects"
              className="p-6 bg-white rounded-lg shadow-md hover:shadow-lg transition-shadow"
            >
              <h2 className="text-2xl font-semibold mb-2">My Subjects</h2>
              <p className="text-gray-600">
                View your enrolled subjects and access their quizzes.
              </p>
            </Link>
          </div>
        </div>
      ) : (
        <div className="space-y-6">
          <p className="text-xl text-gray-600">
            Please log in or register to access the platform features.
          </p>
          <div className="flex justify-center space-x-4">
            <Link
              to="/login"
              className="px-6 py-3 bg-indigo-600 text-white rounded-md hover:bg-indigo-700 transition-colors"
            >
              Login
            </Link>
            <Link
              to="/register"
              className="px-6 py-3 bg-white text-indigo-600 border border-indigo-600 rounded-md hover:bg-indigo-50 transition-colors"
            >
              Register
            </Link>
          </div>
        </div>
      )}
    </div>
  );
} 