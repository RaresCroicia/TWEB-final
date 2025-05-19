import { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { usersAPI } from '../api/api';
import { PaginatedTable } from '../components/PaginatedTable';
import Swal from 'sweetalert2';

interface User {
  id: string;
  username: string;
  email: string;
  roleId: string;
}

interface Role {
  id: string;
  name: string;
}

export function Users() {
  const navigate = useNavigate();
  const [users, setUsers] = useState<User[]>([]);
  const [roles, setRoles] = useState<Role[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [currentPage, setCurrentPage] = useState(1);
  const [totalPages, setTotalPages] = useState(1);

  useEffect(() => {
    checkUserAccess();
  }, []);

  const checkUserAccess = async () => {
    try {
      setLoading(true);
      setError(null);
      
      // Get user ID from localStorage
      const userId = localStorage.getItem('userId');
      if (!userId) {
        setError('You must be logged in to access this page.');
        return;
      }

      // Get user data to check their role
      const userResponse = await usersAPI.getById(userId);
      const user = userResponse.data;

      // Get all roles to find admin role
      const rolesResponse = await usersAPI.getRoles();
      const roles = rolesResponse.data;
      const adminRole = roles.find(role => role.name === 'ADMIN');
      
      if (!adminRole || user.roleId !== adminRole.id) {
        setError('You are not authorized to view this page. Only administrators can access the Users page.');
        return;
      }

      // If user is admin, fetch users and roles
      setRoles(roles); 
      await fetchUsers();
    } catch (error) {
      console.error('Error checking user access:', error);
      setError('Failed to verify access permissions. Please try again.');
    } finally {
      setLoading(false);
    }
  };

  const fetchUsers = async () => {
    try {
      setLoading(true);
      setError(null);
      const response = await usersAPI.getAll();
      setUsers(response.data);
      setTotalPages(Math.ceil(response.data.length / 5));
    } catch (error) {
      console.error('Error fetching users:', error);
      setError('Failed to load users. Please try again.');
    } finally {
      setLoading(false);
    }
  };

  const handleEdit = async (userId: string, newRoleId: string) => {
    try {
      await usersAPI.updateRole(userId, newRoleId);
      Swal.fire({
        icon: 'success',
        title: 'Success!',
        text: 'User role updated successfully.',
      });
      fetchUsers();
    } catch (error) {
      console.error('Error updating user role:', error);
      Swal.fire({
        icon: 'error',
        title: 'Error',
        text: 'Failed to update user role.',
      });
    }
  };

  const handleDelete = async (userId: string) => {
    const result = await Swal.fire({
      title: 'Are you sure?',
      text: "You won't be able to revert this!",
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#3085d6',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Yes, delete it!'
    });

    if (result.isConfirmed) {
      try {
        await usersAPI.delete(userId);
        Swal.fire({
          icon: 'success',
          title: 'Success!',
          text: 'User deleted successfully.',
        });
        fetchUsers();
      } catch (error) {
        console.error('Error deleting user:', error);
        Swal.fire({
          icon: 'error',
          title: 'Error',
          text: 'Failed to delete user.',
        });
      }
    }
  };

  const columns = [
    { header: 'Username', accessor: 'username' },
    { header: 'Email', accessor: 'email' },
    {
      header: 'Role',
      accessor: 'roleId',
      render: (user: User) => {
        const role = roles.find(r => r.id === user.roleId);
        return (
          <span className="px-2 py-1">
            {role?.name || 'No role'}
          </span>
        );
      },
    },
    {
      header: 'Actions',
      accessor: 'actions',
      render: (user: User) => (
        <button
          onClick={() => handleDelete(user.id)}
          className="bg-red-500 text-white px-3 py-1 rounded hover:bg-red-600"
        >
          Delete
        </button>
      ),
    },
  ];

  if (loading) {
    return (
      <div className="flex justify-center items-center h-screen">
        <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-gray-900"></div>
      </div>
    );
  }

  if (error) {
    return (
      <div className="flex flex-col items-center justify-center h-screen">
        <h2 className="text-2xl font-bold text-red-600 mb-4">Access Denied</h2>
        <p className="text-gray-600">{error}</p>
        <button
          onClick={() => navigate('/')}
          className="mt-4 bg-blue-500 text-white px-4 py-2 rounded hover:bg-blue-600"
        >
          Return to Home
        </button>
      </div>
    );
  }

  return (
    <div className="container mx-auto px-4 py-8">
      <h1 className="text-3xl font-bold mb-6">Users Management</h1>
      <PaginatedTable
        data={users}
        columns={columns}
        currentPage={currentPage}
        totalPages={totalPages}
        onPageChange={setCurrentPage}
      />
    </div>
  );
} 