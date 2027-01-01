
use Leetcode;
-- Leetcode 182 Duplicate Emails
SELECT email FROM Person
GROUP BY email
HAVING count(email)>1;


-- Practice 
SELECT * FROM departments AS d
LEFT JOIN employees AS e
ON e.dept_id=d.id;

SELECT d.dept_name, COUNT(e.id) FROM departments AS d
LEFT JOIN employees AS e
ON e.dept_id=d.id
GROUP BY d.dept_name;


SELECT * FROM employee
LEFT JOIN project
ON employee.employee_id=project.employee_id;


-- Leetcode 1075 Project Employees I
SELECT p.project_id, ROUND(AVG(e.experience_years),2) FROM employee AS e
LEFT JOIN project AS p
ON e.employee_id=p.employee_id
GROUP BY p.project_id;

-- Leetcode 1251 Average Selling Price
SELECT p.product_id, ROUND(SUM(p.price*U.units)/SUM(U.units),2) AS average_price FROM Prices AS p
LEFT JOIN unitssold AS U
ON p.product_id=U.product_id
GROUP BY p.product_id;


-- Leetcode 570 Managers with at Least 5 Direct Reports

SELECT * FROM employees;

SELECT e1.name FROM employees AS e1
JOIN employees AS e2
ON e1.id=e2.manager_id
GROUP BY e1.id, e1.name
HAVING COUNT(*)>=2; 

-- Leetcode 1633 Percentage of users Attend a Contest
SELECT * FROM users;
SELECT * FROM register;

SELECT contest_id,ROUND(COUNT(user_id)*100/(SELECT COUNT(*) FROM users),2) AS precentage 
FROM register
GROUP BY contest_id
ORDER BY precentage DESC, contest_id ASC;

-- LeetCode 176, Second Highest Salary
SELECT MAX(salary) AS SecondHighestSalary
FROM Employees
WHERE salary < (SELECT MAX(salary) FROM Employees);