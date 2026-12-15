
use Leetcode;
-- Leetcode 182 Duplicate Emails
SELECT email FROM Person
GROUP BY email
HAVING count(email)>1;
