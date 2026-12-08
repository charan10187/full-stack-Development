-- Leetcode Problem #595  Big Countries

USE Leetcode;

-- Leetcode problem 595
SELECT name, population, area
FROM world
WHERE area>=3000000 OR population>=25000000;


-- Leetcode problem 1757
SELECT product_id FROM Products
WHERE low_fats=recyclable AND low_fats!='N'

