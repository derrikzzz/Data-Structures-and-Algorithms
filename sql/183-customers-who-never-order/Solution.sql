-- LeetCode 183. Customers Who Never Order
--
-- Table Customers(id int primary key, name varchar).
-- Table Orders(id int primary key, customerId int foreign key -> Customers.id).
-- Find all customers who never ordered anything. Return the result table with a
-- single column named Customers, in any order.
--
-- Example: Customers = [(1,Joe),(2,Henry),(3,Sam),(4,Max)], Orders = [(1,3),(2,1)]
--          -> Customers = [Henry, Max]
--
-- Time: O(c + o) with a hash/index lookup on customerId (c = customers, o = orders)
-- Space: O(o) for the subquery's set of customerIds

SELECT Customers.name AS Customers
FROM Customers
WHERE id NOT IN (
    SELECT customerId from Orders
)
