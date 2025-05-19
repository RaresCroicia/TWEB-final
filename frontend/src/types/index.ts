export interface User {
    id: string;
    username: string;
    email: string;
    role: Role;
}

export interface Role {
    id: string;
    name: string;
}

export interface Subject {
    id: string;
    name: string;
    enrolledUserIds: string[];
    quizIds: string[];
}

export interface LoginRequest {
    email: string;
    password: string;
}

export interface RegisterRequest {
    username: string;
    email: string;
    password: string;
}

export interface SubjectEnrollmentRequest {
    subjectId: string;
    userId: string;
} 