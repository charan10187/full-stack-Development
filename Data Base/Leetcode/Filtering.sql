-- Leetcode Series Day1

USE Leetcode;

-- Leetcode Problem #595  Big Countries
SELECT name, population, area
FROM world
WHERE area>=3000000 OR population>=25000000;


-- Leetcode problem 1757
SELECT product_id FROM Products
WHERE low_fats=recyclable AND low_fats!='N'

-- Leetcode problem 584
SELECT * FROM Customer
WHERE referee_id<>2 OR referee_id IS NULL;

-- Leetcode problem 620
SELECT * FROM Cinema
WHERE description<>'boring' AND id%2=1
ORDER BY rating DESC;

-- Leetcode problem 1683
SELECT * FROM Tweets
WHERE CHAR_LENGTH(content)>15;

-- leetcode problem 1148
SELECT  DISTINCT author_id as id FROM views
WHERE author_id=viewer_id
ORDER BY id ASC;

