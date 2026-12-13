use 60_days_challenge;

describe orders;

alter table orders add column amount decimal(12,2);

CREATE TABLE users (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

INSERT INTO users (id, name) VALUES
(1, 'Rahul'),
(2, 'Amit'),
(3, 'Priya'),
(4, 'Neha'),
(5, 'Ravi'),
(6, 'Sneha'),
(7, 'Karan');

INSERT INTO orders
    (id, user_id, amount, status, created_at)
VALUES
    (101, 1, 50000, 'COMPLETED', '2026-08-01 10:00:00'),
    (102, 1, 75000, 'COMPLETED', '2026-08-10 15:30:00'),
    (103, 2, 120000, 'COMPLETED', '2026-08-05 09:00:00'),
    (104, 2, 30000, 'CANCELLED', '2026-08-12 12:00:00'),
    (105, 3, 40000, 'COMPLETED', '2026-07-20 14:00:00'),
    (106, 3, 90000, 'CANCELLED', '2026-08-15 16:00:00'),
    (107, 4, 20000, 'COMPLETED', '2026-08-18 11:00:00'),
    (108, 5, 150000, 'CANCELLED', '2026-08-19 13:00:00');


-- Find all users who have never placed an order.
select * from users where id not in (select user_id from orders);

-- Find total order amount for each user.
select * from users left join (select user_id , sum(amount) as total_orders_sum from orders group by user_id) as temp on users.id = temp.user_id;

-- Find users whose total order amount exceeds ₹1,00,000.
select * from users where id in (select user_id from orders group by user_id having SUM(amount) > 100000);

-- Find the latest order of every user.
-- group by user id -> run max on grouping using created at -> left join with user -> 
select * from users as u join (select  user_id , Max(created_at) as last_order_time from orders group by user_id) as temp on u.id= temp.user_id;

-- Find the second-highest order amount.
select distinct amount from orders order by amount desc limit 1 offset 1;

-- Find the top 3 users by total order value.
-- group by user id, run sum on groupings, order by totoal amount, limit 3, join with user
select id, name, total_amount from users join  (select user_id, Sum(amount) as total_amount from orders group by user_id order by sum(amount) desc limit 3) as temp on users.id = temp.user_id; 



select * from orders;








