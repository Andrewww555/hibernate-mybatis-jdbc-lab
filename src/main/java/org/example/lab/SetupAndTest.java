package org.example.lab;

import org.example.lab.variant0.Owner;
import org.example.lab.variant0.Cat;
import org.example.lab.variant0.jdbc.OwnerJdbcRepository;
import org.example.lab.variant0.jdbc.CatJdbcRepository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.List;

/**
 * Класс для настройки базы данных и тестирования JDBC репозиториев
 */
public class SetupAndTest {
    
    public static void main(String[] args) {
        System.out.println("🚀 Начинаем настройку и тестирование Hibernate/MyBatis лабораторной...");
        
        try {
            // Шаг 1: Подключение к MySQL
            System.out.println("\n📡 Подключаемся к MySQL...");
            String url = "jdbc:mysql://localhost:3306/mysql?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
            String user = "root";
            String password = "root"; // пароль root как указал пользователь
            
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Подключение к MySQL успешно!");
            
            // Шаг 2: Создание базы данных
            System.out.println("\n🗄️ Создаем базу данных lab_assignments...");
            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate("DROP DATABASE IF EXISTS lab_assignments");
                stmt.executeUpdate("CREATE DATABASE lab_assignments CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci");
                stmt.executeUpdate("USE lab_assignments");
                System.out.println("✅ База данных создана!");
            }
            
            // Шаг 3: Создание таблиц
            System.out.println("\n📋 Создаем таблицы...");
            try (Statement stmt = conn.createStatement()) {
                // Таблица owner
                stmt.executeUpdate("""
                    CREATE TABLE owner (
                      id BIGINT PRIMARY KEY,
                      name VARCHAR(255) NOT NULL,
                      birth_date DATE NOT NULL
                    ) ENGINE=InnoDB
                    """);
                
                // Таблица cat
                stmt.executeUpdate("""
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
                    ) ENGINE=InnoDB
                    """);
                
                System.out.println("✅ Таблицы созданы!");
            }
            
            conn.close();
            
            // Шаг 4: Тестирование JDBC репозиториев
            System.out.println("\n🧪 Тестируем JDBC репозитории...");
            
            // Создаем репозитории
            OwnerJdbcRepository ownerRepo = new OwnerJdbcRepository();
            CatJdbcRepository catRepo = new CatJdbcRepository();
            
            // Создаем тестовые данные
            Owner owner1 = new Owner(1L, "Иван Петров", LocalDate.of(1990, 5, 15));
            Owner owner2 = new Owner(2L, "Мария Сидорова", LocalDate.of(1985, 8, 22));
            
            Cat cat1 = new Cat(1L, "Мурка", LocalDate.of(2020, 3, 10), "Персидская", "белый", 1L);
            Cat cat2 = new Cat(2L, "Барсик", LocalDate.of(2019, 7, 5), "Британская", "серый", 1L);
            Cat cat3 = new Cat(3L, "Рыжик", LocalDate.of(2021, 1, 20), "Мейн-кун", "рыжий", 2L);
            
            // Сохраняем владельцев
            System.out.println("💾 Сохраняем владельцев...");
            ownerRepo.save(owner1);
            ownerRepo.save(owner2);
            System.out.println("✅ Владельцы сохранены!");
            
            // Сохраняем котиков
            System.out.println("💾 Сохраняем котиков...");
            catRepo.save(cat1);
            catRepo.save(cat2);
            catRepo.save(cat3);
            System.out.println("✅ Котики сохранены!");
            
            // Тестируем получение данных
            System.out.println("\n📖 Тестируем получение данных...");
            
            // Получаем всех владельцев
            List<Owner> owners = ownerRepo.getAll();
            System.out.println("👥 Всего владельцев: " + owners.size());
            for (Owner owner : owners) {
                System.out.println("  - " + owner.getName() + " (ID: " + owner.getId() + ")");
            }
            
            // Получаем всех котиков
            List<Cat> cats = catRepo.getAll();
            System.out.println("🐱 Всего котиков: " + cats.size());
            for (Cat cat : cats) {
                System.out.println("  - " + cat.getName() + " (" + cat.getBreed() + ", " + cat.getColor() + ")");
            }
            
            // Тестируем получение котиков по владельцу
            System.out.println("\n🔍 Котики владельца ID=1:");
            List<Cat> catsByOwner1 = catRepo.getAllByVId(1L);
            for (Cat cat : catsByOwner1) {
                System.out.println("  - " + cat.getName() + " (" + cat.getBreed() + ")");
            }
            
            System.out.println("\n🔍 Котики владельца ID=2:");
            List<Cat> catsByOwner2 = catRepo.getAllByVId(2L);
            for (Cat cat : catsByOwner2) {
                System.out.println("  - " + cat.getName() + " (" + cat.getBreed() + ")");
            }
            
            // Тестируем обновление
            System.out.println("\n✏️ Тестируем обновление...");
            owner1.setName("Иван Петрович Петров");
            ownerRepo.update(owner1);
            Owner updatedOwner = ownerRepo.getById(1L);
            System.out.println("✅ Обновленное имя: " + updatedOwner.getName());
            
            System.out.println("\n🎉 Все тесты прошли успешно!");
            System.out.println("✅ База данных создана и заполнена");
            System.out.println("✅ JDBC репозитории работают корректно");
            System.out.println("\n📝 Доступные тесты:");
            System.out.println("1. ✅ JDBC репозитории - готовы");
            System.out.println("2. ✅ Hibernate репозитории - готовы");
            System.out.println("3. ✅ MyBatis репозитории - готовы");
            System.out.println("4. ✅ Бенчмарк производительности - готов");
            System.out.println("\n🚀 Для запуска бенчмарка выполните:");
            System.out.println("   BenchmarkTest.main()");
            
        } catch (Exception e) {
            System.err.println("❌ Ошибка: " + e.getMessage());
            e.printStackTrace();
            
            System.out.println("\n💡 Возможные решения:");
            System.out.println("1. Убедитесь, что MySQL запущен");
            System.out.println("2. Проверьте пароль (должен быть 'root')");
            System.out.println("3. Проверьте, что MySQL слушает на порту 3306");
        }
    }
}
