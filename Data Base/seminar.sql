-- MySQL 8 demo: run one block at a time
CREATE DATABASE IF NOT EXISTS seminar;
USE seminar;
DROP TABLE IF EXISTS Students, Departments, Emp, BigStudents;

CREATE TABLE Departments (dept_id INT PRIMARY KEY, dept_name VARCHAR(20));
CREATE TABLE Students (id INT PRIMARY KEY, name VARCHAR(30), dept_id INT);
CREATE TABLE Emp (id INT PRIMARY KEY, name VARCHAR(30), manager_id INT);

INSERT INTO Departments VALUES (10,'CSE'), (20,'ECE'), (30,'MECH');
INSERT INTO Students VALUES (1,'Ravi',10), (2,'Sita',20), (3,'Arjun',NULL);
INSERT INTO Emp VALUES (1,'Kiran',NULL), (2,'Meena',1);

-- 1. INNER JOIN: 2 rows (Ravi, Sita)
SELECT s.name, d.dept_name FROM Students s
INNER JOIN Departments d ON s.dept_id = d.dept_id;

-- 2. LEFT JOIN: 3 rows (Arjun gets NULL)
SELECT s.name, d.dept_name FROM Students s
LEFT JOIN Departments d ON s.dept_id = d.dept_id;

-- 3. RIGHT JOIN: 3 rows (MECH has NULL name)
SELECT s.name, d.dept_name FROM Students s
RIGHT JOIN Departments d ON s.dept_id = d.dept_id;

-- 4. FULL OUTER JOIN in MySQL: 4 rows
SELECT s.name, d.dept_name FROM Students s
LEFT JOIN Departments d ON s.dept_id = d.dept_id
UNION
SELECT s.name, d.dept_name FROM Students s
RIGHT JOIN Departments d ON s.dept_id = d.dept_id;

-- 5. SELF JOIN: Meena | Kiran
SELECT e.name, m.name AS manager FROM Emp e
JOIN Emp m ON e.manager_id = m.id;

-- 6. CROSS JOIN: 9 rows
SELECT s.name, d.dept_name FROM Students s CROSS JOIN Departments d;

-- 7. INDEX demo with 1,00,000 rows
CREATE TABLE BigStudents (id INT PRIMARY KEY, email VARCHAR(50));
SET SESSION cte_max_recursion_depth = 100000;
INSERT INTO BigStudents
WITH RECURSIVE n AS (SELECT 1 AS i UNION ALL SELECT i + 1 FROM n WHERE i < 100000)
SELECT i, CONCAT('user', i, '@mail.com') FROM n;

SELECT * FROM BigStudents;

-- Before index: type = ALL (full table scan)
SELECT * FROM BigStudents WHERE email = 'user99999@mail.com';

CREATE INDEX idx_email ON BigStudents(email);

-- After index: type = ref, key = idx_email, rows = 1
EXPLAIN SELECT * FROM BigStudents WHERE email = 'user99999@mail.com';

USE seminar;

-- remove the index first (skip if it says it doesn't exist)
DROP INDEX idx_email ON BigStudents;

-- WITHOUT index
EXPLAIN ANALYZE SELECT * FROM BigStudents WHERE email = 'user99999@mail.com';

CREATE INDEX idx_email ON BigStudents(email);

-- WITH index
EXPLAIN ANALYZE SELECT * FROM BigStudents WHERE email = 'user99999@mail.com';