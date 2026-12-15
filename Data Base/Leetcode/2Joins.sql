-- Level 2: Joins
USE Leetcode;

-- LeetCode 183, Customers Who Never Order

SELECT name AS Customers FROM Customers as cu
LEFT JOIN Orders AS o
ON cu.id=o.customerid
WHERE o.customerid IS NULL;

-- LeetCode 181, Employees Earning More Than Their Managers
UPDATE Employees SET salary = 100000 WHERE id = 2;
SELECT m.name FROM Employees AS e
JOIN Employees m
ON e.id=m.manager_id
WHERE e.salary<m.salary;

-- Leetcode 197, Rising Temperature
SELECT Today.id FROM Weather AS Today
JOIN Weather AS yesterday
ON DATEDIFF(Today.recordDate,yesterday.recordDate)=1
WHERE today.temperature>yesterday.temperature;


-- (175 and 1581 come later)



