-- MySQL DDL for all variants (0..3)
-- Encoding: UTF-8 (ensure your client uses utf8mb4)

DROP DATABASE IF EXISTS lab_assignments;
CREATE DATABASE lab_assignments CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE lab_assignments;

-- ========================
-- Variant 0: Хозяин / Котик
-- ========================
CREATE TABLE owner (
  id BIGINT PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  birth_date DATE NOT NULL
) ENGINE=InnoDB;

CREATE TABLE cat (
  id BIGINT PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  birth_date DATE NOT NULL,
  breed VARCHAR(255) NOT NULL,
  color ENUM('белый','рыжий','коричневый','серый','чёрный') NOT NULL,
  owner_id BIGINT NOT NULL,
  CONSTRAINT fk_cat_owner FOREIGN KEY (owner_id) REFERENCES owner(id)
    ON UPDATE CASCADE
    ON DELETE RESTRICT
) ENGINE=InnoDB;

-- ========================
-- Variant 1: Улица / Дом
-- ========================
CREATE TABLE street (
  id BIGINT PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  postal_code INT NOT NULL
) ENGINE=InnoDB;

CREATE TABLE house (
  id BIGINT PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  built_date DATE NOT NULL,
  floors INT NOT NULL,
  building_type ENUM('жилое помещение','коммерческое помещение','гараж','подсобное помещение') NOT NULL,
  street_id BIGINT NOT NULL,
  CONSTRAINT fk_house_street FOREIGN KEY (street_id) REFERENCES street(id)
    ON UPDATE CASCADE
    ON DELETE RESTRICT
) ENGINE=InnoDB;

-- ========================
-- Variant 2: Марка автомобиля / Модель автомобиля
-- ========================
CREATE TABLE car_brand (
  id BIGINT PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  founded_date DATE NOT NULL
) ENGINE=InnoDB;

CREATE TABLE car_model (
  id BIGINT PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  length INT NOT NULL,
  width INT NOT NULL,
  body_type ENUM('седан','хэтчбек','универсал','купе','пикап','родстер') NOT NULL,
  brand_id BIGINT NOT NULL,
  CONSTRAINT fk_car_model_brand FOREIGN KEY (brand_id) REFERENCES car_brand(id)
    ON UPDATE CASCADE
    ON DELETE RESTRICT
) ENGINE=InnoDB;

-- ========================
-- Variant 3: Сотрудник / Задача
-- ========================
CREATE TABLE employee (
  id BIGINT PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  birth_date INT NOT NULL -- per spec: Дата рождения Int
) ENGINE=InnoDB;

CREATE TABLE task (
  id BIGINT PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  deadline DATE NOT NULL,
  description INT NOT NULL, -- per spec: Описание Int
  task_type ENUM('новый функционал','ошибка','улучшение','аналитика') NOT NULL,
  employee_id BIGINT NOT NULL,
  CONSTRAINT fk_task_employee FOREIGN KEY (employee_id) REFERENCES employee(id)
    ON UPDATE CASCADE
    ON DELETE RESTRICT
) ENGINE=InnoDB;

-- Index suggestions for FK lookups (optional but recommended)
CREATE INDEX idx_cat_owner_id ON cat(owner_id);
CREATE INDEX idx_house_street_id ON house(street_id);
CREATE INDEX idx_car_model_brand_id ON car_model(brand_id);
CREATE INDEX idx_task_employee_id ON task(employee_id);
