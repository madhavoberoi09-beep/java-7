CREATE TABLE Employee (
    EmpID INT PRIMARY KEY AUTO_INCREMENT,
    Name VARCHAR(100),
    Salary DOUBLE
);

INSERT INTO Employee (Name, Salary) VALUES
('Alice', 55000),
('Bob', 60000),
('Charlie', 70000);
