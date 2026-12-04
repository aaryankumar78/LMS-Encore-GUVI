CREATE DATABASE IF NOT EXISTS smart_lms
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE smart_lms;

CREATE TABLE IF NOT EXISTS users (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(150) NOT NULL UNIQUE,
  password_hash VARCHAR(255) NOT NULL,
  role ENUM('STUDENT','ADMIN') NOT NULL DEFAULT 'STUDENT',
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS courses (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  title VARCHAR(150) NOT NULL,
  description TEXT,
  instructor VARCHAR(100) NOT NULL,
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS enrollments (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT NOT NULL,
  course_id BIGINT NOT NULL,
  enrolled_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  UNIQUE KEY unique_user_course (user_id, course_id),
  CONSTRAINT fk_enrollment_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
  CONSTRAINT fk_enrollment_course FOREIGN KEY (course_id) REFERENCES courses(id) ON DELETE CASCADE
);

-- Demo admin login: admin@smartlms.com / Admin@123
-- Change this password after first login in a real deployment.
INSERT INTO users(name, email, password_hash, role)
SELECT 'LMS Admin', 'admin@smartlms.com', 'pbkdf2$120000$U21hcnRMTVNBZG1pblNhbHQyNg==$NaZBh4oyJ0iSSJAPY8yR0jHl0W1YG8dFYZvhltqPYCk=', 'ADMIN'
WHERE NOT EXISTS (SELECT 1 FROM users WHERE email = 'admin@smartlms.com');

INSERT INTO courses(title, description, instructor)
SELECT 'Java Programming', 'Learn Java fundamentals, OOP and exception handling.', 'Smart LMS Team'
WHERE NOT EXISTS (SELECT 1 FROM courses WHERE title = 'Java Programming');

INSERT INTO courses(title, description, instructor)
SELECT 'Database Essentials', 'Understand relational tables, SQL and database design.', 'Smart LMS Team'
WHERE NOT EXISTS (SELECT 1 FROM courses WHERE title = 'Database Essentials');

INSERT INTO courses(title, description, instructor)
SELECT 'Web Development Basics', 'Learn the building blocks of responsive web applications.', 'Smart LMS Team'
WHERE NOT EXISTS (SELECT 1 FROM courses WHERE title = 'Web Development Basics');
