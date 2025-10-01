CREATE DATABASE IF NOT EXISTS spring_jwt_example_db;
USE spring_jwt_example_db;

CREATE TABLE users (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(100) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  roles VARCHAR(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE employees (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  position VARCHAR(100),
  salary DECIMAL(15,2)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Purpose: seed some initial users and employees for manual testing.
-- Passwords below are bcrypt hashes for the plaintext password 'password'
-- Use secure passwords in production.
-- Note: we store roles without the ROLE_ prefix (e.g. ADMIN, USER) so UserService maps them to Spring roles.

INSERT INTO users (username, password, roles) VALUES
('prasad', '$2a$10$4K1d2KNxm6XcpYsENft2sOsMgqUKBoT2AptzmGksJkysfhUuHKd8K', 'ADMIN'),
('siraj', '$2a$10$HlIx8Tcg2K1E83ohj1/bTeqz1B.nNFj/AJV09WNrBOMHZKb2tDYkK', 'USER');

INSERT INTO employees (name, position, salary) VALUES
('Sachin Tendulkar', 'Manager', 90000.00),
('Ricky Ponting', 'Developer', 75000.00);