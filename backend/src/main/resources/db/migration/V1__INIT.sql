DROP SCHEMA IF EXISTS project CASCADE;
CREATE SCHEMA project;
SET search_path = project, pg_catalog;

-- Roles table
CREATE TABLE roles (
    id uuid DEFAULT gen_random_uuid(),
    name text NOT NULL UNIQUE,
    PRIMARY KEY (id)
);

-- Users table
CREATE TABLE users (
    id uuid DEFAULT gen_random_uuid(),
    username text NOT NULL UNIQUE,
    email text NOT NULL UNIQUE,
    password text NOT NULL,
    role_id uuid NOT NULL,
    PRIMARY KEY (id),
    FOREIGN KEY (role_id) REFERENCES roles(id)
);

-- Subjects table
CREATE TABLE subjects (
    id uuid DEFAULT gen_random_uuid(),
    name text NOT NULL UNIQUE,
    PRIMARY KEY (id)
);

-- User-Subject enrollment table
CREATE TABLE user_subject (
    user_id uuid NOT NULL,
    subject_id uuid NOT NULL,
    PRIMARY KEY (user_id, subject_id),
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (subject_id) REFERENCES subjects(id)
);

-- Quizzes table
CREATE TABLE quizzes (
    id uuid DEFAULT gen_random_uuid(),
    name text NOT NULL,
    subject_id uuid NOT NULL,
    PRIMARY KEY (id),
    FOREIGN KEY (subject_id) REFERENCES subjects(id)
);

-- Questions table
CREATE TABLE questions (
    id uuid DEFAULT gen_random_uuid(),
    question_text text NOT NULL,
    answer1 text NOT NULL,
    answer2 text NOT NULL,
    answer3 text NOT NULL,
    answer4 text NOT NULL,
    correct_answer integer NOT NULL CHECK (correct_answer BETWEEN 1 AND 4),
    quiz_id uuid NOT NULL,
    PRIMARY KEY (id),
    FOREIGN KEY (quiz_id) REFERENCES quizzes(id)
);

-- Submissions table
CREATE TABLE submissions (
    id uuid DEFAULT gen_random_uuid(),
    user_id uuid NOT NULL,
    quiz_id uuid NOT NULL,
    question_id uuid NOT NULL,
    selected_answer integer NOT NULL CHECK (selected_answer BETWEEN 1 AND 4),
    is_correct boolean,
    submitted_at timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (quiz_id) REFERENCES quizzes(id),
    FOREIGN KEY (question_id) REFERENCES questions(id)
);

-- Insert initial roles
INSERT INTO roles (name) VALUES
('ADMIN'),
('USER');


