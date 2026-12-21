-- LeetCode 586. Customer Placing the Largest Number of Orders
--
-- Table Orders(order_number int primary key, customer_number int).
-- Find the customer_number of the customer who placed the largest number of orders.
-- The test cases guarantee exactly one customer has more orders than any other.
--
-- Example: Orders = [(1,1),(2,2),(3,3),(4,3)] -> customer_number = 3
--
-- Group orders by customer, sort the groups by order count, and keep the top one.
--
-- Time: O(n + c log c) — one pass to group n orders, then sort c customer groups
-- Space: O(c) for the per-customer counts

SELECT customer_number
FROM Orders
GROUP BY customer_number
ORDER BY COUNT(order_number) DESC
LIMIT 1;
