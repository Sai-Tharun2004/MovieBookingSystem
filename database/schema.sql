-- Fresh, separate database; does not drop or modify the reference project database.
CREATE DATABASE IF NOT EXISTS movie_booking_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE movie_booking_db;

CREATE TABLE IF NOT EXISTS users (
 id INT AUTO_INCREMENT PRIMARY KEY,
 name VARCHAR(100) NOT NULL,
 email VARCHAR(120) NOT NULL UNIQUE,
 contact VARCHAR(20) NOT NULL,
 password_hash VARCHAR(255) NOT NULL,
 role ENUM('USER','ADMIN') NOT NULL DEFAULT 'USER',
 created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS movies (
 id INT AUTO_INCREMENT PRIMARY KEY,
 title VARCHAR(150) NOT NULL,
 genre VARCHAR(60) NOT NULL,
 language VARCHAR(40) NOT NULL,
 duration INT NOT NULL,
 description TEXT NOT NULL,
 poster_url VARCHAR(1000) NOT NULL DEFAULT '',
 active BOOLEAN NOT NULL DEFAULT TRUE,
 CHECK (duration BETWEEN 1 AND 600)
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS theaters (
 id INT AUTO_INCREMENT PRIMARY KEY,
 name VARCHAR(120) NOT NULL,
 location VARCHAR(150) NOT NULL,
 active BOOLEAN NOT NULL DEFAULT TRUE
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS screens (
 id INT AUTO_INCREMENT PRIMARY KEY,
 theater_id INT NOT NULL,
 name VARCHAR(60) NOT NULL,
 row_count INT NOT NULL,
 seats_per_row INT NOT NULL,
 UNIQUE KEY unique_screen (theater_id,name),
 FOREIGN KEY (theater_id) REFERENCES theaters(id),
 CHECK (row_count BETWEEN 1 AND 12),
 CHECK (seats_per_row BETWEEN 1 AND 20)
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS shows (
 id INT AUTO_INCREMENT PRIMARY KEY,
 movie_id INT NOT NULL,
 screen_id INT NOT NULL,
 start_time DATETIME NOT NULL,
 end_time DATETIME NOT NULL,
 price DECIMAL(9,2) NOT NULL,
 UNIQUE KEY unique_show (screen_id,start_time),
 FOREIGN KEY (movie_id) REFERENCES movies(id),
 FOREIGN KEY (screen_id) REFERENCES screens(id),
 CHECK (price > 0)
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS bookings (
 id INT AUTO_INCREMENT PRIMARY KEY,
 user_id INT NOT NULL,
 show_id INT NOT NULL,
 seat_labels VARCHAR(255) NOT NULL,
 seat_count INT NOT NULL,
 total DECIMAL(10,2) NOT NULL,
 status ENUM('CONFIRMED','CANCELLED') NOT NULL DEFAULT 'CONFIRMED',
 created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
 cancelled_at DATETIME NULL,
 FOREIGN KEY (user_id) REFERENCES users(id),
 FOREIGN KEY (show_id) REFERENCES shows(id),
 UNIQUE KEY booking_show (id,show_id)
) ENGINE=InnoDB;
-- Unique primary key protects against double booking; released when cancelled.
CREATE TABLE IF NOT EXISTS booked_seats (
 show_id INT NOT NULL,
 seat_label VARCHAR(5) NOT NULL,
 booking_id INT NOT NULL,
 PRIMARY KEY (show_id,seat_label),
 FOREIGN KEY (show_id) REFERENCES shows(id),
 FOREIGN KEY (booking_id,show_id) REFERENCES bookings(id,show_id)
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS reviews (
 id INT AUTO_INCREMENT PRIMARY KEY,
 booking_id INT NOT NULL UNIQUE,
 rating INT NOT NULL,
 comment VARCHAR(1000) NOT NULL,
 status ENUM('PENDING','APPROVED','REJECTED') NOT NULL DEFAULT 'PENDING',
 created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
 FOREIGN KEY (booking_id) REFERENCES bookings(id),
 CHECK (rating BETWEEN 1 AND 5)
) ENGINE=InnoDB;
