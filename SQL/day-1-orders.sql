select database();

use 60_days_challenge;

-- your code goes here
create table orders(
  id INT  primary key ,
  user_id INT  ,
  product_id INT  ,
  quantity INT  ,
  status VARCHAR(20) ,
  created_at Timestamp  
);

INSERT INTO orders
(id, user_id, product_id, quantity, status, created_at)
VALUES
(1, 101, 501, 2, 'COMPLETED', '2026-08-01 10:00:00'),
(2, 101, 502, 3, 'COMPLETED', '2026-08-02 10:00:00'),
(3, 101, 503, 1, 'PENDING',   '2026-08-03 10:00:00'),
(4, 101, 504, 5, 'COMPLETED', '2026-08-04 10:00:00'),
(5, 101, 505, 2, 'COMPLETED', '2026-08-05 10:00:00'),
(6, 101, 506, 4, 'CANCELLED', '2026-08-06 10:00:00'),
(7, 101, 507, 3, 'COMPLETED', '2026-08-07 10:00:00'),
(8, 101, 508, 6, 'COMPLETED', '2026-08-08 10:00:00'),
(9, 101, 509, 2, 'COMPLETED', '2026-08-09 10:00:00'),
(10, 101, 510, 4, 'COMPLETED', '2026-08-10 10:00:00'),
(11, 101, 511, 7, 'COMPLETED', '2026-08-11 10:00:00'),
(12, 101, 512, 1, 'COMPLETED', '2026-08-12 10:00:00'),
(13, 102, 501, 5, 'COMPLETED', '2026-08-01 11:00:00'),
(14, 102, 502, 2, 'COMPLETED', '2026-08-02 11:00:00'),
(15, 102, 503, 4, 'PENDING',   '2026-08-03 11:00:00'),
(16, 102, 504, 6, 'COMPLETED', '2026-08-04 11:00:00'),
(17, 102, 505, 3, 'COMPLETED', '2026-08-05 11:00:00'),
(18, 102, 506, 5, 'COMPLETED', '2026-08-06 11:00:00'),
(19, 102, 507, 8, 'COMPLETED', '2026-08-07 11:00:00'),
(20, 102, 508, 4, 'COMPLETED', '2026-08-08 11:00:00'),
(21, 103, 501, 10, 'COMPLETED', '2026-08-01 12:00:00'),
(22, 103, 502, 8, 'COMPLETED', '2026-08-02 12:00:00'),
(23, 103, 503, 6, 'PENDING',   '2026-08-03 12:00:00'),
(24, 103, 504, 9, 'COMPLETED', '2026-08-04 12:00:00'),
(25, 103, 505, 7, 'COMPLETED', '2026-08-05 12:00:00'),
(26, 103, 506, 5, 'COMPLETED', '2026-08-06 12:00:00'),
(27, 104, 501, 3, 'COMPLETED', '2026-08-01 13:00:00'),
(28, 104, 502, 4, 'COMPLETED', '2026-08-02 13:00:00'),
(29, 104, 503, 2, 'CANCELLED', '2026-08-03 13:00:00'),
(30, 104, 504, 5, 'COMPLETED', '2026-08-04 13:00:00'),
(31, 105, 501, 20, 'COMPLETED', '2026-08-01 14:00:00'),
(32, 105, 502, 15, 'COMPLETED', '2026-08-02 14:00:00');

select * from orders;

-- Find the number of orders placed by each user.
select user_id, count(id) as total_orders from orders group by orders.user_id;

-- Find users who have placed more than 10 orders.
select user_id  from orders group by orders.user_id having count(*) >=10;

-- Find the latest order for every user.
select * from orders o join  
	(select  user_id , MAX(created_at ) as last_order_ts  from orders group by orders.user_id) as e
	on o.user_id = e.user_id and o.created_at = e.last_order_ts ;

-- Find the top 5 users by total quantity ordered.
select user_id, sum(quantity) as total_qunaity from orders group by orders.user_id order by sum(quantity) desc limit 3;



