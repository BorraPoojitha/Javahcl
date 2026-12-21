-- Create Database
CREATE DATABASE food_del_db;

-- Use Database
USE food_del_db;

-- Customers Table
CREATE TABLE customers (
    customer_id INT AUTO_INCREMENT PRIMARY KEY,
    customer_name VARCHAR(100) NOT NULL,
    phone VARCHAR(15) NOT NULL,
    city VARCHAR(50) NOT NULL
);

-- Restaurants Table
CREATE TABLE restaurants (
    restaurant_id INT AUTO_INCREMENT PRIMARY KEY,
    restaurant_name VARCHAR(100) NOT NULL,
    city VARCHAR(50) NOT NULL
);

-- Menu Items Table
CREATE TABLE menu_items (
    item_id INT AUTO_INCREMENT PRIMARY KEY,
    restaurant_id INT NOT NULL,
    item_name VARCHAR(100) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    
    CONSTRAINT fk_menu_restaurant
    FOREIGN KEY (restaurant_id)
    REFERENCES restaurants(restaurant_id)
);

-- Orders Table
CREATE TABLE orders (
    order_id INT AUTO_INCREMENT PRIMARY KEY,
    customer_id INT NOT NULL,
    restaurant_id INT NOT NULL,
    order_date DATE NOT NULL,
    status VARCHAR(30) NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL,

    CONSTRAINT fk_orders_customer
    FOREIGN KEY (customer_id)
    REFERENCES customers(customer_id),

    CONSTRAINT fk_orders_restaurant
    FOREIGN KEY (restaurant_id)
    REFERENCES restaurants(restaurant_id)
);

-- Order Items Table
CREATE TABLE order_items (
    order_id INT NOT NULL,
    item_id INT NOT NULL,
    quantity INT NOT NULL,

    PRIMARY KEY (order_id, item_id),

    CONSTRAINT fk_orderitems_order
    FOREIGN KEY (order_id)
    REFERENCES orders(order_id),

    CONSTRAINT fk_orderitems_item
    FOREIGN KEY (item_id)
    REFERENCES menu_items(item_id)
);

-- Payments Table
CREATE TABLE payments (
    payment_id INT AUTO_INCREMENT PRIMARY KEY,
    order_id INT NOT NULL UNIQUE,
    payment_method VARCHAR(40) NOT NULL,
    payment_status VARCHAR(40) NOT NULL,
    amount DECIMAL(10,2) NOT NULL,

    CONSTRAINT fk_payments_order
    FOREIGN KEY (order_id)
    REFERENCES orders(order_id)
);

-- Sample Data

INSERT INTO customers (customer_name, phone, city) VALUES
('Ravi Kumar', '9876543210', 'Hyderabad'),
('Suresh Reddy', '9123456780', 'Vijayawada'),
('Anjali Sharma', '9988776655', 'Bengaluru'),
('Priya Singh', '9012345678', 'Chennai'),
('Rahul Verma', '9090909090', 'Hyderabad');

INSERT INTO restaurants (restaurant_name, city) VALUES
('Pizza Hut', 'Hyderabad'),
('Dominos', 'Vijayawada'),
('Burger King', 'Bengaluru'),
('Paradise Biryani', 'Hyderabad'),
('KFC', 'Chennai');

INSERT INTO menu_items (restaurant_id, item_name, price) VALUES
(1, 'Veg Pizza', 249.00),
(1, 'Cheese Pizza', 299.00),
(2, 'Farmhouse Pizza', 349.00),
(2, 'Garlic Bread', 129.00),
(3, 'Whopper Burger', 199.00),
(3, 'French Fries', 99.00),
(4, 'Chicken Biryani', 299.00),
(4, 'Mutton Biryani', 399.00),
(5, 'Zinger Burger', 189.00),
(5, 'Hot Wings', 229.00);

INSERT INTO orders
(customer_id, restaurant_id, order_date, status, total_amount)
VALUES
(1, 1, '2024-01-10', 'Delivered', 548.00),
(2, 2, '2024-01-12', 'Delivered', 478.00),
(3, 3, '2024-01-15', 'Pending', 298.00),
(4, 4, '2024-01-18', 'Delivered', 698.00),
(5, 5, '2024-01-20', 'Cancelled', 189.00);

INSERT INTO order_items (order_id, item_id, quantity) VALUES
(1, 1, 1),
(1, 2, 1),
(2, 3, 1),
(2, 4, 1),
(3, 5, 1),
(3, 6, 1),
(4, 7, 1),
(4, 8, 1),
(5, 9, 1);

INSERT INTO payments
(order_id, payment_method, payment_status, amount)
VALUES
(1, 'UPI', 'Paid', 548.00),
(2, 'Credit Card', 'Paid', 478.00),
(3, 'Cash on Delivery', 'Pending', 298.00),
(4, 'Debit Card', 'Paid', 698.00),
(5, 'UPI', 'Refunded', 189.00);

Select * from payments;
Select * from order_items;
Select * from orders;
Select * from menu_items;
Select * from restaurants;
Select * from customers;

-- INSERT OPERATION

INSERT INTO customers (customer_name, phone, city)
VALUES
('prudhvi', '9182063355', 'patai'),
('raghu', '9182063355', 'patai');


-- SELECT ALL RECORDS

SELECT * FROM customers;

SELECT * FROM restaurants;

SELECT * FROM menu_items;

SELECT * FROM orders;

SELECT * FROM order_items;

SELECT * FROM payments;


-- IN OPERATOR

SELECT *
FROM customers
WHERE city IN ('patai', 'pune', 'earth515');


-- NOT IN OPERATOR

SELECT *
FROM customers
WHERE city NOT IN ('patai', 'pune', 'earth515');


-- BETWEEN OPERATOR

SELECT *
FROM menu_items
WHERE price BETWEEN 100 AND 500;


-- LIKE OPERATOR (Contains 65)

SELECT *
FROM menu_items
WHERE item_name LIKE '%65%';


-- LIKE OPERATOR (Second character is e)

SELECT *
FROM menu_items
WHERE item_name LIKE '_e%';


-- UPDATE OPERATION

-- UPDATE customers
-- SET phone = '100'
-- WHERE customer_id = 20;


-- DELETE OPERATION

-- DELETE FROM menu_items
-- WHERE item_id = 1;


-- TRUNCATE TABLE

-- TRUNCATE TABLE customers;


-- DROP TABLE

-- DROP TABLE customers;


-- INNER JOIN (TWO TABLES)

SELECT
    c.customer_name,
    o.order_id,
    o.order_date,
    o.total_amount
FROM customers c
INNER JOIN orders o
ON c.customer_id = o.customer_id;


-- INNER JOIN (THREE TABLES)

SELECT
    c.customer_name,
    o.order_id,
    o.order_date,
    r.restaurant_name,
    o.total_amount
FROM customers c
INNER JOIN orders o
ON c.customer_id = o.customer_id
INNER JOIN restaurants r
ON o.restaurant_id = r.restaurant_id;


-- LEFT JOIN

SELECT
    c.customer_name,
    o.order_id,
    o.total_amount
FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id;


-- RIGHT JOIN

SELECT
    c.customer_name,
    o.order_id,
    o.total_amount
FROM customers c
RIGHT JOIN orders o
ON c.customer_id = o.customer_id;


-- FULL OUTER JOIN USING UNION

SELECT
    c.customer_name,
    o.order_id,
    o.total_amount
FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id

UNION

SELECT
    c.customer_name,
    o.order_id,
    o.total_amount
FROM customers c
RIGHT JOIN orders o
ON c.customer_id = o.customer_id;


-- FULL OUTER JOIN USING UNION ALL

SELECT
    c.customer_name,
    o.order_id,
    o.total_amount
FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id

UNION ALL

SELECT
    c.customer_name,
    o.order_id,
    o.total_amount
FROM customers c
RIGHT JOIN orders o
ON c.customer_id = o.customer_id
WHERE c.customer_id IS NULL;


-- CROSS JOIN

SELECT
    c.customer_name,
    r.restaurant_name
FROM customers c
CROSS JOIN restaurants r;


-- SELF JOIN (Customers from the same city)

SELECT
    c1.customer_name AS customer1,
    c2.customer_name AS customer2,
    c1.city
FROM customers c1
INNER JOIN customers c2
ON c1.city = c2.city
AND c1.customer_id < c2.customer_id;
show databases;
