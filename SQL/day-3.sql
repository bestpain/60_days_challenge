select database();
use 60_days_challenge;

-- Find: user name + total order amount for every user. Include users who have no orders.

select * from users left join (select user_id, sum(amount) from orders group by user_id) as temp on temp.user_id = users.id;

-- Find users whose total order amount is greater than the average total order amount across all users.
SELECT user_id
FROM orders
GROUP BY user_id
HAVING SUM(amount) > (
    SELECT AVG(total_amount)
    FROM (
        SELECT user_id, SUM(amount) AS total_amount
        FROM orders
        GROUP BY user_id
    ) t
);

-- Find the second-highest order amount.
select distinct amount from orders order by amount desc limit 1 offset 1;

-- Find users who have placed at least one order greater than ₹50,000.
-- Try solving it using a correlated EXISTS query.
select * from users where exists (select 1 from orders where orders.user_id = users.id and orders.amount>50000);


-- Find users who have at least one completed order.
select * from users u where exists (select 1 from orders o where o.user_id = u.id and o.status = 'COMPLETED');
-- Find users who have at least one completed order.
select * from users u join orders o where o.user_id= u.id and o.status = 'COMPLETED';
-- Find users who have never placed an order.
select * from users u where not exists (select 1 from orders o where o.user_id = u.id);
-- Find users who have placed an order greater than ₹50,000.
select * from users u where exists (select 1 from orders o where u.id = o.user_id and o.amount > 50000); 
