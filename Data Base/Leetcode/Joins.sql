-- Level 2: Joins
USE Leetcode;

-- LeetCode 183, Customers Who Never Order

SELECT name AS Customers FROM Customers as cu
LEFT JOIN Orders AS o
ON cu.id=o.customerid
WHERE o.customerid IS NULL;

-- LeetCode 181, Employees Earning More Than Their Managers
