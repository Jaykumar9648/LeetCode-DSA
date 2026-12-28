# Write  your MySQL query statement below
-- SELECT a.name AS Customers
-- FROM Customers AS a
-- LEFT JOIN Orders AS b
-- ON a.id = b.customerId
-- WHERE b.customerId IS NULL;
select name as customers
from customers
where id not in
(select customerid from orders);