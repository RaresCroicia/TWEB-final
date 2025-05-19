import React from 'react';
import { Link, useNavigate } from 'react-router-dom';

export function Navbar() {
    const navigate = useNavigate();
    const isAuthenticated = !!localStorage.getItem('token');

    const handleLogout = () => {
        localStorage.removeItem('token');
        navigate('/login');
    };

    return (
        <nav className="bg-gray-800 text-white p-4">
            <div className="container mx-auto flex justify-between items-center">
                <div className="flex space-x-4">
                    <Link to="/" className="hover:text-gray-300">
                        Home
                    </Link>
                    {isAuthenticated && (
                        <>
                            <Link to="/subjects" className="hover:text-gray-300">
                                Subjects
                            </Link>
                            <Link to="/users" className="hover:text-gray-300">
                                Users
                            </Link>
                            <Link to="/my-subjects" className="hover:text-gray-300">
                                My Subjects
                            </Link>
                            <Link to="/feedback" className="hover:text-gray-300">
                                Feedback
                            </Link>
                        </>
                    )}
                </div>
                <div className="flex space-x-4">
                    {isAuthenticated ? (
                        <button
                            onClick={handleLogout}
                            className="hover:text-gray-300"
                        >
                            Logout
                        </button>
                    ) : (
                        <>
                            <Link to="/login" className="hover:text-gray-300">
                                Login
                            </Link>
                            <Link to="/register" className="hover:text-gray-300">
                                Register
                            </Link>
                        </>
                    )}
                </div>
            </div>
        </nav>
    );
} 