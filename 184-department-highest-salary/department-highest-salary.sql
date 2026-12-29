# Write your MySQL query statement below
SELECT  b.name as Department , a.name as Employee , a.salary as Salary
FROM Employee as a
JOIN Department as b
ON a.departmentId=b.id
WHERE a.salary=(
    SELECT MAX(e2.salary)
    FROM Employee as e2
    WHERE e2.departmentId=a.departmentId
);
