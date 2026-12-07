// Problem: Classes With at Least 5 Students
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: mysql
// Verdict: Accepted
// URL: https://leetcode.com/problems/classes-with-at-least-5-students/
// Solved on: 2026-12-07T19:18:33.967Z


SELECT class
FROM Courses
GROUP BY class
HAVING COUNT(student) >= 5;
