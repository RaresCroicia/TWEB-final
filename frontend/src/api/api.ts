import axios from 'axios';

const API_URL = 'http://localhost:8080/api';

// Create axios instance with default config
const api = axios.create({
    baseURL: API_URL,
    headers: {
        'Content-Type': 'application/json',
    },
});

// Add request interceptor to add auth token
api.interceptors.request.use(
    (config) => {
        const token = localStorage.getItem('token');
        if (token) {
            config.headers.Authorization = `Bearer ${token}`;
        }
        return config;
    },
    (error) => {
        return Promise.reject(error);
    }
);

// Add response interceptor to handle errors
api.interceptors.response.use(
    (response) => response,
    (error) => {
        if (error.response) {
            switch (error.response.status) {
                case 401:
                    // Handle unauthorized
                    localStorage.removeItem('token');
                    localStorage.removeItem('userEmail');
                    window.location.href = '/login';
                    break;
                case 403:
                    // Handle forbidden
                    console.error('Access forbidden');
                    break;
                case 404:
                    // Handle not found
                    console.error('Resource not found');
                    break;
                default:
                    console.error('An error occurred');
            }
        }
        return Promise.reject(error);
    }
);

// Auth API calls
export const authAPI = {
    login: (email: string, password: string) => 
        api.post('/auth/login', { email, password }),
    register: (username: string, email: string, password: string) =>
        api.post('/auth/register', { username, email, password }),
};

// Subjects API calls
export const subjectsAPI = {
    getAll: () => api.get('/subjects'),
    getById: (id: string) => api.get(`/subjects/${id}`),
    getByUserId: (userId: string) => api.get(`/subjects/user/${userId}`),
    create: (name: string) => api.post('/subjects', { name }),
    update: (id: string, name: string) => api.put(`/subjects/${id}`, { name }),
    delete: (id: string) => api.delete(`/subjects/${id}`),
    enroll: (subjectId: string, userId: string) => 
        api.post('/subjects/enroll', { subjectId, userId }),
    unenroll: (subjectId: string, userId: string) =>
        api.post('/subjects/unenroll', { subjectId, userId }),
};

// Users API calls
export const usersAPI = {
    getAll: () => api.get('/users'),
    getById: (id: string) => api.get(`/users/${id}`),
    update: (id: string, data: any) => api.put(`/users/${id}`, data),
    delete: (id: string) => api.delete(`/users/${id}`),
    getRoles: () => api.get('/roles'),
    updateRole: (userId: string, roleId: string) => api.put(`/users/${userId}/role`, { roleId }),
};

// Roles API calls
export const rolesAPI = {
    getAll: () => api.get('/roles'),
    getById: (id: string) => api.get(`/roles/${id}`),
};

// Feedback API calls
export const feedbackAPI = {
    submitFeedback: (message: string) => api.post('/feedback', { message }),
};

export default api; 