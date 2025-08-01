-- Insert admin account (username: admin@gmail.com, password: Admin@123)
INSERT INTO customer (email, full_name, password, address, phone, role)
VALUES ('admin@gmail.com', 'Admin User', '$2a$10$VMHzbgE1ljjl8hyuXWCRZOMFm9HdUPhG84fv9AqkhtAVnPrrRQ5va', 'Admin Lane', '9876543210', 'ADMIN');

-- Insert Admin User (Make sure passwords are encoded if you're using Spring Security)
INSERT INTO users (id, full_name, email, password, address, phone, role)
VALUES (1, 'Admin User', 'admin@gmail.com', '$2a$10$ZQ7Q9vw7EJoU8cAeWyHlOeF5oLVp9ZK7OiH5f3jzCB8Oy8bMKujR2', 'Admin HQ', '9999999999', 'ADMIN');

-- Insert Sample Customer
INSERT INTO users (id, full_name, email, password, address, phone, role)
VALUES (2, 'John Doe', 'john@example.com', '$2a$10$w1WpkFgORlyEoxN1zwT/GugNa1kI3IqXz1w6ub4B8Z.NyFe8.AXZy', '123 Market St', '8888888888', 'USER');

-- Insert Products
INSERT INTO products (id, name, price, quantity)
VALUES 
(101, 'Organic Rice', 50.0, 100),
(102, 'Wheat Flour', 45.0, 80),
(103, 'Toor Dal', 90.0, 60),
(104, 'Sugar', 40.0, 70);

