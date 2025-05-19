import { useState, useEffect } from 'react';
import { subjectsAPI } from '../api/api';
import { PaginatedTable } from '../components/PaginatedTable';
import type { Subject } from '../types';
import Swal from 'sweetalert2';

export function MySubjects() {
  const [subjects, setSubjects] = useState<Subject[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [currentPage, setCurrentPage] = useState(1);
  const [totalPages, setTotalPages] = useState(1);

  const fetchMySubjects = async () => {
    try {
      setLoading(true);
      setError(null);
      const userId = localStorage.getItem('userId');
      if (!userId) {
        throw new Error('User ID not found');
      }
      const response = await subjectsAPI.getByUserId(userId);
      setSubjects(response.data);
      setTotalPages(Math.ceil(response.data.length / 5));
    } catch (error) {
      console.error('Error fetching subjects:', error);
      setError('Failed to load your subjects');
      Swal.fire({
        icon: 'error',
        title: 'Error',
        text: 'Failed to load your subjects. Please try again.',
      });
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchMySubjects();
  }, []);

  const handleUnenroll = async (subject: Subject) => {
    const result = await Swal.fire({
      title: 'Are you sure?',
      text: 'Do you want to unenroll from this subject?',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#3085d6',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Yes, unenroll',
    });

    if (result.isConfirmed) {
      try {
        const userId = localStorage.getItem('userId');
        if (!userId) {
          throw new Error('User ID not found');
        }
        await subjectsAPI.unenroll(subject.id, userId);
        Swal.fire({
          icon: 'success',
          title: 'Success!',
          text: 'You have been unenrolled from the subject.',
        });
        fetchMySubjects();
      } catch (error) {
        Swal.fire({
          icon: 'error',
          title: 'Error',
          text: 'Failed to unenroll from subject.',
        });
      }
    }
  };

  const columns = [
    { header: 'Name', accessor: 'name' },
    { header: 'Enrolled Users', accessor: (subject: Subject) => subject.enrolledUserIds.length },
    { header: 'Quizzes', accessor: (subject: Subject) => subject.quizIds.length },
    {
      header: 'Actions',
      accessor: 'actions',
      render: (subject: Subject) => (
        <button
          onClick={() => handleUnenroll(subject)}
          className="text-red-600 hover:text-red-900"
        >
          Unenroll
        </button>
      ),
    },
  ];

  if (loading) {
    return (
      <div className="flex justify-center items-center h-64">
        <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-indigo-600"></div>
      </div>
    );
  }

  if (error) {
    return (
      <div className="text-center text-red-600">
        <p>{error}</p>
        <button
          onClick={fetchMySubjects}
          className="mt-4 px-4 py-2 bg-indigo-600 text-white rounded hover:bg-indigo-700"
        >
          Retry
        </button>
      </div>
    );
  }

  return (
    <div className="container mx-auto px-4 py-8">
      <h1 className="text-2xl font-bold mb-6">My Subjects</h1>
      <PaginatedTable
        data={subjects}
        columns={columns}
        currentPage={currentPage}
        totalPages={totalPages}
        onPageChange={setCurrentPage}
      />
    </div>
  );
} 