package org.example.lab;

import org.example.lab.variant0.Owner;
import org.example.lab.variant0.Cat;
import org.example.lab.variant0.jdbc.OwnerJdbcRepository;
import org.example.lab.variant0.jdbc.CatJdbcRepository;

import org.example.lab.variant1.Street;
import org.example.lab.variant1.House;
import org.example.lab.variant1.jdbc.StreetJdbcRepository;
import org.example.lab.variant1.jdbc.HouseJdbcRepository;

import org.example.lab.variant2.CarBrand;
import org.example.lab.variant2.CarModel;
import org.example.lab.variant2.jdbc.CarBrandJdbcRepository;
import org.example.lab.variant2.jdbc.CarModelJdbcRepository;

import org.example.lab.variant3.Employee;
import org.example.lab.variant3.Task;
import org.example.lab.variant3.jdbc.EmployeeJdbcRepository;
import org.example.lab.variant3.jdbc.TaskJdbcRepository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.List;

/**
 * Комплексный тест для всех вариантов заданий
 */
public class AllVariantsTest {
    
    public static void main(String[] args) {
        System.out.println("🚀 Запуск комплексного теста всех вариантов...");
        System.out.println("=" .repeat(60));
        
        try {
            // Подключение к MySQL и создание БД
            setupDatabase();
            
            // Тест Варианта 0: Хозяин/Котик
            testVariant0();
            
            // Тест Варианта 1: Улица/Дом
            testVariant1();
            
            // Тест Варианта 2: Марка/Модель автомобиля
            testVariant2();
            
            // Тест Варианта 3: Сотрудник/Задача
            testVariant3();
            
            System.out.println("\n🎉 Все тесты прошли успешно!");
            System.out.println("✅ Все 4 варианта реализованы и работают корректно");
            
        } catch (Exception e) {
            System.err.println("❌ Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void setupDatabase() throws Exception {
        System.out.println("\n📡 Подключаемся к MySQL и создаем БД...");
        
        String url = "jdbc:mysql://localhost:3306/mysql?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
        Connection conn = DriverManager.getConnection(url, "root", "root");
        
        try (Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("DROP DATABASE IF EXISTS lab_assignments");
            stmt.executeUpdate("CREATE DATABASE lab_assignments CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci");
            stmt.executeUpdate("USE lab_assignments");
            
            // Создаем все таблицы
            createAllTables(stmt);
        }
        
        conn.close();
        System.out.println("✅ База данных и таблицы созданы!");
    }
    
    private static void createAllTables(Statement stmt) throws Exception {
        // Вариант 0: Хозяин/Котик
        stmt.executeUpdate("""
            CREATE TABLE owner (
              id BIGINT PRIMARY KEY,
              name VARCHAR(255) NOT NULL,
              birth_date DATE NOT NULL
            ) ENGINE=InnoDB
            """);
        
        stmt.executeUpdate("""
            CREATE TABLE cat (
              id BIGINT PRIMARY KEY,
              name VARCHAR(255) NOT NULL,
              birth_date DATE NOT NULL,
              breed VARCHAR(255) NOT NULL,
              color ENUM('белый','рыжий','коричневый','серый','чёрный') NOT NULL,
              owner_id BIGINT NOT NULL,
              CONSTRAINT fk_cat_owner FOREIGN KEY (owner_id) REFERENCES owner(id)
                ON UPDATE CASCADE ON DELETE RESTRICT
            ) ENGINE=InnoDB
            """);
        
        // Вариант 1: Улица/Дом
        stmt.executeUpdate("""
            CREATE TABLE street (
              id BIGINT PRIMARY KEY,
              name VARCHAR(255) NOT NULL,
              postal_code INT NOT NULL
            ) ENGINE=InnoDB
            """);
        
        stmt.executeUpdate("""
            CREATE TABLE house (
              id BIGINT PRIMARY KEY,
              name VARCHAR(255) NOT NULL,
              built_date DATE NOT NULL,
              floors INT NOT NULL,
              building_type ENUM('жилое помещение','коммерческое помещение','гараж','подсобное помещение') NOT NULL,
              street_id BIGINT NOT NULL,
              CONSTRAINT fk_house_street FOREIGN KEY (street_id) REFERENCES street(id)
                ON UPDATE CASCADE ON DELETE RESTRICT
            ) ENGINE=InnoDB
            """);
        
        // Вариант 2: Марка/Модель автомобиля
        stmt.executeUpdate("""
            CREATE TABLE car_brand (
              id BIGINT PRIMARY KEY,
              name VARCHAR(255) NOT NULL,
              founded_date DATE NOT NULL
            ) ENGINE=InnoDB
            """);
        
        stmt.executeUpdate("""
            CREATE TABLE car_model (
              id BIGINT PRIMARY KEY,
              name VARCHAR(255) NOT NULL,
              length INT NOT NULL,
              width INT NOT NULL,
              body_type ENUM('седан','хэтчбек','универсал','купе','пикап','родстер') NOT NULL,
              brand_id BIGINT NOT NULL,
              CONSTRAINT fk_car_model_brand FOREIGN KEY (brand_id) REFERENCES car_brand(id)
                ON UPDATE CASCADE ON DELETE RESTRICT
            ) ENGINE=InnoDB
            """);
        
        // Вариант 3: Сотрудник/Задача
        stmt.executeUpdate("""
            CREATE TABLE employee (
              id BIGINT PRIMARY KEY,
              name VARCHAR(255) NOT NULL,
              birth_date INT NOT NULL
            ) ENGINE=InnoDB
            """);
        
        stmt.executeUpdate("""
            CREATE TABLE task (
              id BIGINT PRIMARY KEY,
              name VARCHAR(255) NOT NULL,
              deadline DATE NOT NULL,
              description INT NOT NULL,
              task_type ENUM('новый функционал','ошибка','улучшение','аналитика') NOT NULL,
              employee_id BIGINT NOT NULL,
              CONSTRAINT fk_task_employee FOREIGN KEY (employee_id) REFERENCES employee(id)
                ON UPDATE CASCADE ON DELETE RESTRICT
            ) ENGINE=InnoDB
            """);
    }
    
    private static void testVariant0() {
        System.out.println("\n🐱 ТЕСТ ВАРИАНТА 0: Хозяин/Котик");
        
        OwnerJdbcRepository ownerRepo = new OwnerJdbcRepository();
        CatJdbcRepository catRepo = new CatJdbcRepository();
        
        // Создаем тестовые данные
        Owner owner = new Owner(1L, "Иван Петров", LocalDate.of(1990, 5, 15));
        Cat cat = new Cat(1L, "Мурка", LocalDate.of(2020, 3, 10), "Персидская", "белый", 1L);
        
        // Тестируем CRUD
        ownerRepo.save(owner);
        catRepo.save(cat);
        
        Owner savedOwner = ownerRepo.getById(1L);
        Cat savedCat = catRepo.getById(1L);
        List<Cat> catsByOwner = catRepo.getAllByVId(1L);
        
        System.out.println("  ✅ Владелец: " + savedOwner.getName());
        System.out.println("  ✅ Котик: " + savedCat.getName() + " (" + savedCat.getBreed() + ")");
        System.out.println("  ✅ Котиков у владельца: " + catsByOwner.size());
    }
    
    private static void testVariant1() {
        System.out.println("\n🏠 ТЕСТ ВАРИАНТА 1: Улица/Дом");
        
        StreetJdbcRepository streetRepo = new StreetJdbcRepository();
        HouseJdbcRepository houseRepo = new HouseJdbcRepository();
        
        // Создаем тестовые данные
        Street street = new Street(1L, "Ленина", 123456);
        House house = new House(1L, "Дом №1", LocalDate.of(2020, 1, 1), 5, "жилое помещение", 1L);
        
        // Тестируем CRUD
        streetRepo.save(street);
        houseRepo.save(house);
        
        Street savedStreet = streetRepo.getById(1L);
        House savedHouse = houseRepo.getById(1L);
        List<House> housesByStreet = houseRepo.getAllByVId(1L);
        
        System.out.println("  ✅ Улица: " + savedStreet.getName() + " (индекс: " + savedStreet.getPostalCode() + ")");
        System.out.println("  ✅ Дом: " + savedHouse.getName() + " (" + savedHouse.getFloors() + " этажей)");
        System.out.println("  ✅ Домов на улице: " + housesByStreet.size());
    }
    
    private static void testVariant2() {
        System.out.println("\n🚗 ТЕСТ ВАРИАНТА 2: Марка/Модель автомобиля");
        
        CarBrandJdbcRepository brandRepo = new CarBrandJdbcRepository();
        CarModelJdbcRepository modelRepo = new CarModelJdbcRepository();
        
        // Создаем тестовые данные
        CarBrand brand = new CarBrand(1L, "Toyota", LocalDate.of(1937, 8, 28));
        CarModel model = new CarModel(1L, "Camry", 4885, 1840, "седан", 1L);
        
        // Тестируем CRUD
        brandRepo.save(brand);
        modelRepo.save(model);
        
        CarBrand savedBrand = brandRepo.getById(1L);
        CarModel savedModel = modelRepo.getById(1L);
        List<CarModel> modelsByBrand = modelRepo.getAllByVId(1L);
        
        System.out.println("  ✅ Марка: " + savedBrand.getName() + " (основана: " + savedBrand.getFoundedDate() + ")");
        System.out.println("  ✅ Модель: " + savedModel.getName() + " (" + savedModel.getBodyType() + ")");
        System.out.println("  ✅ Моделей у марки: " + modelsByBrand.size());
    }
    
    private static void testVariant3() {
        System.out.println("\n👨‍💼 ТЕСТ ВАРИАНТА 3: Сотрудник/Задача");
        
        EmployeeJdbcRepository employeeRepo = new EmployeeJdbcRepository();
        TaskJdbcRepository taskRepo = new TaskJdbcRepository();
        
        // Создаем тестовые данные
        Employee employee = new Employee(1L, "Анна Сидорова", 1995); // birth_date как INT!
        Task task = new Task(1L, "Разработать API", LocalDate.of(2024, 12, 31), 12345, "новый функционал", 1L); // description как INT!
        
        // Тестируем CRUD
        employeeRepo.save(employee);
        taskRepo.save(task);
        
        Employee savedEmployee = employeeRepo.getById(1L);
        Task savedTask = taskRepo.getById(1L);
        List<Task> tasksByEmployee = taskRepo.getAllByVId(1L);
        
        System.out.println("  ✅ Сотрудник: " + savedEmployee.getName() + " (родился: " + savedEmployee.getBirthDate() + ")");
        System.out.println("  ✅ Задача: " + savedTask.getName() + " (тип: " + savedTask.getTaskType() + ")");
        System.out.println("  ✅ Задач у сотрудника: " + tasksByEmployee.size());
    }
}
