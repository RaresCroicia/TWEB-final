import { useState, useEffect } from 'react';
import { subjectsAPI } from '../api/api';
import { PaginatedTable } from '../components/PaginatedTable';
import type { Subject } from '../types';
import Swal from 'sweetalert2';

export function Subjects() {
  const [subjects, setSubjects] = useState<Subject[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [currentPage, setCurrentPage] = useState(1);
  const [totalPages, setTotalPages] = useState(1);

  const fetchSubjects = async () => {
    try {
      setLoading(true);
      setError(null);
      const response = await subjectsAPI.getAll();
      setSubjects(response.data);
      setTotalPages(Math.ceil(response.data.length / 5));
    } catch (error) {
      console.error('Error fetching subjects:', error);
      setError('Failed to load subjects');
      Swal.fire({
        icon: 'error',
        title: 'Error',
        text: 'Failed to load subjects. Please try again.',
      });
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchSubjects();
  }, []);

  const handleCreate = async () => {
    const { value: name } = await Swal.fire({
      title: 'Create Subject',
      input: 'text',
      inputLabel: 'Subject Name',
      inputPlaceholder: 'Enter subject name',
      showCancelButton: true,
      inputValidator: (value: string) => {
        if (!value) {
          return 'You need to enter a name!';
        }
      },
    });

    if (name) {
      try {
        await subjectsAPI.create(name);
        Swal.fire({
          icon: 'success',
          title: 'Success!',
          text: 'Subject created successfully.',
        });
        fetchSubjects();
      } catch (error) {
        Swal.fire({
          icon: 'error',
          title: 'Error',
          text: 'Failed to create subject.',
        });
      }
    }
  };

  const handleEdit = async (subject: Subject) => {
    const { value: name } = await Swal.fire({
      title: 'Edit Subject',
      input: 'text',
      inputLabel: 'Subject Name',
      inputValue: subject.name,
      showCancelButton: true,
      inputValidator: (value: string) => {
        if (!value) {
          return 'You need to enter a name!';
        }
      },
    });

    if (name) {
      try {
        await subjectsAPI.update(subject.id, name);
        Swal.fire({
          icon: 'success',
          title: 'Success!',
          text: 'Subject updated successfully.',
        });
        fetchSubjects();
      } catch (error) {
        Swal.fire({
          icon: 'error',
          title: 'Error',
          text: 'Failed to update subject.',
        });
      }
    }
  };

  const handleDelete = async (subject: Subject) => {
    const result = await Swal.fire({
      title: 'Are you sure?',
      text: "You won't be able to revert this!",
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#3085d6',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Yes, delete it!',
    });

    if (result.isConfirmed) {
      try {
        await subjectsAPI.delete(subject.id);
        Swal.fire({
          icon: 'success',
          title: 'Deleted!',
          text: 'Subject has been deleted.',
        });
        fetchSubjects();
      } catch (error) {
        Swal.fire({
          icon: 'error',
          title: 'Error',
          text: 'Failed to delete subject.',
        });
      }
    }
  };

  const handleEnroll = async (subject: Subject) => {
    try {
      const userId = localStorage.getItem('userId');
      if (!userId) {
        throw new Error('User ID not found');
      }

      if (subject.enrolledUserIds.includes(userId)) {
        // Unenroll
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
          await subjectsAPI.unenroll(subject.id, userId);
          Swal.fire({
            icon: 'success',
            title: 'Success!',
            text: 'You have been unenrolled from the subject.',
          });
        }
      } else {
        // Enroll
        await subjectsAPI.enroll(subject.id, userId);
        Swal.fire({
          icon: 'success',
          title: 'Success!',
          text: 'You have been enrolled in the subject.',
        });
      }
      fetchSubjects();
    } catch (error) {
      Swal.fire({
        icon: 'error',
        title: 'Error',
        text: 'Failed to update enrollment status.',
      });
    }
  };

  const columns = [
    { header: 'Name', accessor: 'name' },
    { header: 'Enrolled Users', accessor: (subject: Subject) => subject.enrolledUserIds.length },
    { header: 'Quizzes', accessor: (subject: Subject) => subject.quizIds.length },
    {
      header: 'Actions',
      accessor: 'actions',
      render: (subject: Subject) => {
        const userId = localStorage.getItem('userId');
        const isEnrolled = userId && subject.enrolledUserIds.includes(userId);
        
        return (
          <div className="space-x-2">
            <button
              onClick={() => handleEnroll(subject)}
              className={`${
                isEnrolled 
                  ? 'text-red-600 hover:text-red-900' 
                  : 'text-green-600 hover:text-green-900'
              }`}
            >
              {isEnrolled ? 'Unenroll' : 'Enroll'}
            </button>
            <button
              onClick={() => handleEdit(subject)}
              className="text-indigo-600 hover:text-indigo-900"
            >
              Edit
            </button>
            <button
              onClick={() => handleDelete(subject)}
              className="text-red-600 hover:text-red-900"
            >
              Delete
            </button>
          </div>
        );
      },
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
          onClick={fetchSubjects}
          className="mt-4 px-4 py-2 bg-indigo-600 text-white rounded hover:bg-indigo-700"
        >
          Retry
        </button>
      </div>
    );
  }

  return (
    <div className="container mx-auto px-4 py-8">
      <div className="flex justify-between items-center mb-6">
        <h1 className="text-2xl font-bold">Subjects</h1>
        <button
          onClick={handleCreate}
          className="bg-indigo-600 text-white px-4 py-2 rounded hover:bg-indigo-700"
        >
          Create Subject
        </button>
      </div>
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