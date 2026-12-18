SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";

CREATE DATABASE IF NOT EXISTS `kinoteatr` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `kinoteatr`;

DROP TABLE IF EXISTS `tickets`;
DROP TABLE IF EXISTS `sessions`;
DROP TABLE IF EXISTS `staff`;
DROP TABLE IF EXISTS `movies`;
DROP TABLE IF EXISTS `halls`;

CREATE TABLE `halls` (
  `id_hall` int(11) NOT NULL AUTO_INCREMENT,
  `hall_name` varchar(50) NOT NULL,
  `hall_type` varchar(30) NOT NULL,
  `capacity` int(11) NOT NULL,
  PRIMARY KEY (`id_hall`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE `movies` (
  `id_movie` int(11) NOT NULL AUTO_INCREMENT,
  `title` varchar(100) NOT NULL,
  `genre` varchar(50) NOT NULL,
  `duration_min` int(11) NOT NULL,
  `age_rating` varchar(10) NOT NULL,
  PRIMARY KEY (`id_movie`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE `staff` (
  `id_staff` int(11) NOT NULL AUTO_INCREMENT,
  `fam` varchar(40) NOT NULL,
  `name` varchar(40) NOT NULL,
  `otchestvo` varchar(40) DEFAULT NULL,
  `position` varchar(50) NOT NULL,
  `phone` varchar(20) NOT NULL,
  PRIMARY KEY (`id_staff`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE `sessions` (
  `id_session` int(11) NOT NULL AUTO_INCREMENT,
  `id_movie` int(11) NOT NULL,
  `id_hall` int(11) NOT NULL,
  `session_date` date NOT NULL,
  `session_time` time NOT NULL,
  `base_price` decimal(10,2) NOT NULL,
  PRIMARY KEY (`id_session`),
  KEY `id_movie` (`id_movie`),
  KEY `id_hall` (`id_hall`),
  CONSTRAINT `sessions_ibfk_1` FOREIGN KEY (`id_movie`) REFERENCES `movies` (`id_movie`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `sessions_ibfk_2` FOREIGN KEY (`id_hall`) REFERENCES `halls` (`id_hall`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE `tickets` (
  `id_ticket` int(11) NOT NULL AUTO_INCREMENT,
  `id_session` int(11) NOT NULL,
  `id_staff` int(11) NOT NULL,
  `row_num` int(11) NOT NULL,
  `seat_num` int(11) NOT NULL,
  `sale_date` date NOT NULL,
  `final_price` decimal(10,2) NOT NULL,
  PRIMARY KEY (`id_ticket`),
  KEY `id_session` (`id_session`),
  KEY `id_staff` (`id_staff`),
  CONSTRAINT `tickets_ibfk_1` FOREIGN KEY (`id_session`) REFERENCES `sessions` (`id_session`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `tickets_ibfk_2` FOREIGN KEY (`id_staff`) REFERENCES `staff` (`id_staff`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

INSERT INTO `halls` (`id_hall`, `hall_name`, `hall_type`, `capacity`) VALUES
(1, 'Зал №1 (Большой)', 'IMAX 3D', 240),
(2, 'Зал №2 (Синий)', '2D', 120),
(3, 'Зал №3 (Красный)', '3D', 150),
(4, 'Зал №4 (VIP)', 'VIP-комфорт', 40),
(5, 'Зал №5 (Малый)', '2D', 80),
(6, 'Зал №6 (Атмос)', 'Dolby Atmos', 180),
(7, 'Зал №7 (Семейный)', '2D', 100),
(8, 'Зал №8 (Премьер)', 'IMAX 2D', 220),
(9, 'Зал №9 (Арт-хаус)', '2D', 60),
(10, 'Зал №10 (Люкс)', 'VIP-комфорт', 32);

INSERT INTO `movies` (`id_movie`, `title`, `genre`, `duration_min`, `age_rating`) VALUES
(1, 'Дюна: Часть вторая', 'Фантастика', 166, '16+'),
(2, 'Мастер и Маргарита', 'Драма', 157, '18+'),
(3, 'Бременские музыканты', 'Приключения', 116, '6+'),
(4, 'Оппенгеймер', 'Биография', 180, '18+'),
(5, 'Холоп 2', 'Комедия', 119, '12+'),
(6, 'Головоломка 2', 'Мультфильм', 96, '6+'),
(7, 'Гладиатор 2', 'Боевик', 148, '18+'),
(8, 'Волшебник Изумрудного города', 'Фэнтези', 105, '6+'),
(9, 'Интерстеллар (повторный прокат)', 'Фантастика', 169, '12+'),
(10, 'Граф Монте-Кристо', 'Приключения', 178, '12+');

INSERT INTO `staff` (`id_staff`, `fam`, `name`, `otchestvo`, `position`, `phone`) VALUES
(1, 'Иванов', 'Алексей', 'Сергеевич', 'Старший кассир', '89034501122'),
(2, 'Петрова', 'Мария', 'Андреевна', 'Кассир', '89113402211'),
(3, 'Сидоров', 'Дмитрий', 'Олегович', 'Администратор зала', '89281112233'),
(4, 'Кузнецова', 'Елена', 'Викторовна', 'Кассир', '89054445566'),
(5, 'Смирнов', 'Игорь', 'Николаевич', 'Менеджер проката', '89187778899'),
(6, 'Волкова', 'Анна', 'Павловна', 'Кассир', '89263334455'),
(7, 'Морозов', 'Артем', 'Денисович', 'Киномеханик', '89095556677'),
(8, 'Новикова', 'Ольга', 'Игоревна', 'Кассир', '89168889900'),
(9, 'Федоров', 'Максим', 'Алексеевич', 'Администратор', '89032221100'),
(10, 'Соколова', 'Наталья', 'Сергеевна', 'Старший менеджер', '89259990011');

INSERT INTO `sessions` (`id_session`, `id_movie`, `id_hall`, `session_date`, `session_time`, `base_price`) VALUES
(1, 1, 1, '2026-12-12', '10:30:00', 550.00),
(2, 2, 2, '2026-12-12', '12:00:00', 400.00),
(3, 3, 7, '2026-12-12', '13:15:00', 350.00),
(4, 4, 6, '2026-12-12', '15:00:00', 500.00),
(5, 5, 3, '2026-12-12', '17:20:00', 420.00),
(6, 6, 5, '2026-12-12', '18:40:00', 380.00),
(7, 7, 8, '2026-12-12', '20:00:00', 600.00),
(8, 8, 4, '2026-12-12', '21:10:00', 950.00),
(9, 9, 1, '2026-12-13', '19:00:00', 580.00),
(10, 10, 10, '2026-12-13', '21:30:00', 1100.00);

INSERT INTO `tickets` (`id_ticket`, `id_session`, `id_staff`, `row_num`, `seat_num`, `sale_date`, `final_price`) VALUES
(1, 1, 1, 5, 12, '2026-12-12', 550.00),
(2, 1, 1, 5, 13, '2026-12-12', 550.00),
(3, 2, 2, 3, 8, '2026-12-12', 400.00),
(4, 3, 4, 4, 10, '2026-12-12', 350.00),
(5, 4, 2, 7, 15, '2026-12-12', 500.00),
(6, 5, 6, 6, 9, '2026-12-12', 420.00),
(7, 6, 8, 2, 5, '2026-12-12', 380.00),
(8, 7, 1, 10, 14, '2026-12-12', 600.00),
(9, 8, 4, 2, 3, '2026-12-12', 950.00),
(10, 9, 6, 8, 11, '2026-12-12', 580.00);

COMMIT;
