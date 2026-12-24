-- SQL practice setup (MySQL)
-- Run the whole script once. Safe to re-run: it drops and recreates the database.

DROP DATABASE IF EXISTS Leetcode ;
CREATE DATABASE Leetcode;
USE Leetcode;

-- =========================================================
-- Level 1: Filtering
-- =========================================================

-- LeetCode 595: Big Countries
CREATE TABLE World (
  name       VARCHAR(50) PRIMARY KEY,
  continent  VARCHAR(50),
  area       INT,
  population INT,
  gdp        BIGINT
);
INSERT INTO World VALUES
('Afghanistan', 'Asia',   652230,   25500100, 20343000000),
('Albania',     'Europe', 28748,    2831741,  12960000000),
('Algeria',     'Africa', 2381741,  37100000, 188681000000),
('Andorra',     'Europe', 468,      78115,    3712000000),
('Angola',      'Africa', 1246700,  20609294, 100990000000);

-- LeetCode 1757: Recyclable and Low Fat Products
CREATE TABLE Products (
  product_id INT PRIMARY KEY,
  low_fats   ENUM('Y', 'N'),
  recyclable ENUM('Y', 'N')
);
INSERT INTO Products VALUES
(0, 'Y', 'N'),
(1, 'Y', 'Y'),
(2, 'N', 'Y'),
(3, 'Y', 'Y'),
(4, 'N', 'N');

-- LeetCode 584: Find Customer Referee
CREATE TABLE Customer (
  id         INT PRIMARY KEY,
  name       VARCHAR(50),
  referee_id INT
);
INSERT INTO Customer VALUES
(1, 'Will', NULL),
(2, 'Jane', NULL),
(3, 'Alex', 2),
(4, 'Bill', NULL),
(5, 'Zack', 1),
(6, 'Mark', 2);

-- LeetCode 620: Not Boring Movies
CREATE TABLE Cinema (
  id          INT PRIMARY KEY,
  movie       VARCHAR(50),
  description VARCHAR(50),
  rating      FLOAT
);
INSERT INTO Cinema VALUES
(1, 'War',       'great 3D',   8.9),
(2, 'Science',   'fiction',    8.5),
(3, 'irish',     'boring',     6.2),
(4, 'Ice song',  'Fantacy',    8.6),
(5, 'House card','Interesting',9.1);

-- LeetCode 1683: Invalid Tweets
CREATE TABLE Tweets (
  tweet_id INT PRIMARY KEY,
  content  VARCHAR(100)
);
INSERT INTO Tweets VALUES
(1, 'Let us Code'),
(2, 'More than fifteen chars are here!');

-- LeetCode 1148: Article Views I
CREATE TABLE Views (
  article_id INT,
  author_id  INT,
  viewer_id  INT,
  view_date  DATE
);
INSERT INTO Views VALUES
(1, 3, 5, '2019-08-01'),
(1, 3, 6, '2019-08-02'),
(2, 7, 7, '2019-08-01'),
(2, 7, 6, '2019-08-02'),
(4, 7, 1, '2019-07-22'),
(3, 4, 4, '2019-07-21'),
(3, 4, 4, '2019-07-21');

-- =========================================================
-- Level 2: Joins and self-joins
-- (the tables from our join quiz)
-- =========================================================

CREATE TABLE Departments (
  id        INT PRIMARY KEY,
  dept_name VARCHAR(50)
);
INSERT INTO Departments VALUES
(10, 'Engineering'),
(20, 'Sales'),
(30, 'HR');

CREATE TABLE Employees (
  id         INT PRIMARY KEY,
  name       VARCHAR(50),
  dept_id    INT,
  manager_id INT,
  salary     INT
);
INSERT INTO Employees VALUES
(1, 'Asha',  10, NULL, 90000),
(2, 'Ravi',  10, 1,    70000),
(3, 'Meena', 20, 1,    60000),
(4, 'Kiran', NULL, 2,  50000);

-- LeetCode 183: Customers Who Never Order
CREATE TABLE Customers (
  id   INT PRIMARY KEY,
  name VARCHAR(50)
);
INSERT INTO Customers VALUES
(1, 'Joe'),
(2, 'Henry'),
(3, 'Sam'),
(4, 'Max');

CREATE TABLE Orders (
  id         INT PRIMARY KEY,
  customerId INT
);
INSERT INTO Orders VALUES
(1, 3),
(2, 1);

-- LeetCode 197: Rising Temperature
CREATE TABLE Weather (
  id          INT PRIMARY KEY,
  recordDate  DATE,
  temperature INT
);
INSERT INTO Weather VALUES
(1, '2015-01-01', 10),
(2, '2015-01-02', 25),
(3, '2015-01-03', 20),
(4, '2015-01-04', 30);

-- =========================================================
-- Level 3: Aggregation
-- =========================================================

-- LeetCode 182: Duplicate Emails
CREATE TABLE Person (
  id    INT PRIMARY KEY,
  email VARCHAR(100)
);
INSERT INTO Person VALUES
(1, 'a@example.com'),
(2, 'b@example.com'),
(3, 'a@example.com');

-- Quick check: every table should have rows
SELECT 'World' AS tbl, COUNT(*) AS row_count FROM World
UNION ALL SELECT 'Products', COUNT(*) FROM Products
UNION ALL SELECT 'Customer', COUNT(*) FROM Customer
UNION ALL SELECT 'Cinema', COUNT(*) FROM Cinema
UNION ALL SELECT 'Tweets', COUNT(*) FROM Tweets
UNION ALL SELECT 'Views', COUNT(*) FROM Views
UNION ALL SELECT 'Departments', COUNT(*) FROM Departments
UNION ALL SELECT 'Employees', COUNT(*) FROM Employees
UNION ALL SELECT 'Customers', COUNT(*) FROM Customers
UNION ALL SELECT 'Orders', COUNT(*) FROM Orders
UNION ALL SELECT 'Weather', COUNT(*) FROM Weather
UNION ALL SELECT 'Person', COUNT(*) FROM Person;

USE Leetcode;

CREATE TABLE Project (
  project_id  INT,
  employee_id INT
);
INSERT INTO Project VALUES (1, 1), (1, 2), (1, 3), (2, 1), (2, 4);

CREATE TABLE Employee (
  employee_id      INT PRIMARY KEY,
  name             VARCHAR(50),
  experience_years INT
);
INSERT INTO Employee VALUES
(1, 'Khaled', 3),
(2, 'Ali', 2),
(3, 'John', 1),
(4, 'Doe', 2);

USE Leetcode;

CREATE TABLE Prices (
  product_id INT,
  start_date DATE,
  end_date   DATE,
  price      INT
);
INSERT INTO Prices VALUES
(1, '2019-02-17', '2019-02-28', 5),
(1, '2019-03-01', '2019-03-22', 20),
(2, '2019-02-01', '2019-02-20', 15),
(2, '2019-02-21', '2019-03-31', 30);

CREATE TABLE UnitsSold (
  product_id    INT,
  purchase_date DATE,
  units         INT
);
INSERT INTO UnitsSold VALUES
(1, '2019-02-25', 100),
(1, '2019-03-01', 15),
(2, '2019-02-10', 200),
(2, '2019-03-22', 30);

USE Leetcode;

CREATE TABLE Users (
  user_id   INT PRIMARY KEY,
  user_name VARCHAR(50)
);
INSERT INTO Users VALUES (6, 'Alice'), (2, 'Bob'), (7, 'Alex');

CREATE TABLE Register (
  contest_id INT,
  user_id    INT,
  PRIMARY KEY (contest_id, user_id)
);
INSERT INTO Register VALUES
(215, 6), (209, 2), (208, 2), (210, 6), (208, 6), (209, 7),
(209, 6), (215, 7), (208, 7), (210, 2), (207, 2), (210, 7);