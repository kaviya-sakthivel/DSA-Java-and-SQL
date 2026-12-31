# Write your MySQL query statement below
Select class from Courses
Group By class
Having Count(student)>=5;