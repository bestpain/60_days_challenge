CREATE TABLE departments (
    id INT PRIMARY KEY,
    name VARCHAR(100)
);

CREATE TABLE employees (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    department_id INT,
    manager_id INT,
    salary DECIMAL(10,2),
    FOREIGN KEY (department_id) REFERENCES departments(id),
    FOREIGN KEY (manager_id) REFERENCES employees(id)
);

INSERT INTO departments (id, name) VALUES
(1, 'Engineering'),
(2, 'HR'),
(3, 'Finance'),
(4, 'Marketing'),
(5, 'Technology'),
(6, 'Legal');       -- intentionally no employees


INSERT INTO employees
(id, name, department_id, manager_id, salary)
VALUES
(1, 'Alice',   1, NULL, 120000),
(2, 'Bob',     1, 1,    90000),
(3, 'Charlie', 1, 1,    110000),

(4, 'David',   2, NULL, 80000),
(5, 'Eva',     2, 4,    60000),

(6, 'Frank',   3, NULL, 100000),
(7, 'Grace',   3, 6,    70000),

(8, 'Helen',   4, NULL, 90000),
(9, 'Ian',     4, 8,    50000),

(10, 'Jack',   5, NULL, 130000),
(11, 'Kate',   5, 10,   100000),
(12, 'Leo',    5, 10,   100000);





-- Find employees who earn more than their department's average salary.
SELECT id, name, department_id
FROM employees p
WHERE p.salary > (
    SELECT AVG(salary)
    FROM employees c
    WHERE c.department_id = p.department_id
);


-- Find departments that have no employees.
select * from Departments d where not exists (select 1 from employees where d.id = Employees.department_id);

-- Find employees whose manager belongs to a different department.
select * from Employees as p join employees as c on p.manager_id=c.id where p.department_id != c.department_id;

-- Find the employee(s) with the highest salary in each department.
-- If two employees tie, both should appear.
select * from employees e where salary = (select max(salary) from employees c 
                                          where c.department_id = e.department_id);
