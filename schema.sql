CREATE DATABASE IF NOT EXISTS student_db;
USE student_db;

CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    group_name VARCHAR(50) NOT NULL
);

INSERT INTO students (name, group_name) VALUES
('Aliya Serik', '24.246'),
('Dias Akhmet', '24.246'),
('Madina Omar', '24.247');
