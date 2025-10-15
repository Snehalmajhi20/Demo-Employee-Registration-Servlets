create database Servlets;
show databases;
use Servlets;
CREATE TABLE employee (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    email VARCHAR(100),
    password VARCHAR(100),
    phone VARCHAR(15),
    gender ENUM('male', 'female', 'other'),
    job VARCHAR(50)
);
select * from employee;
desc employee;
