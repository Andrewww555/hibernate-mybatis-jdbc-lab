package org.example.lab;

import org.example.lab.common.Repository;
import org.example.lab.variant0.Owner;
import org.example.lab.variant0.Cat;
import org.example.lab.variant0.jdbc.OwnerJdbcRepository;
import org.example.lab.variant0.jdbc.CatJdbcRepository;
import org.example.lab.variant0.hibernate.OwnerHibernateRepository;
import org.example.lab.variant0.hibernate.CatHibernateRepository;
import org.example.lab.variant0.hibernate.OwnerEntity;
import org.example.lab.variant0.hibernate.CatEntity;
import org.example.lab.variant0.mybatis.OwnerMyBatisRepository;
import org.example.lab.variant0.mybatis.CatMyBatisRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Бенчмарк для сравнения производительности JDBC, Hibernate и MyBatis
 */
public class BenchmarkTest {

    public static void main(String[] args) {
        System.out.println("🚀 Запуск бенчмарка производительности...");
        System.out.println("Сравниваем: JDBC vs Hibernate vs MyBatis");
        System.out.println("=" .repeat(60));

        // Создаем тестовые данные
        List<Owner> testOwners = createTestOwners(100);
        List<Cat> testCats = createTestCats(100);

        // JDBC тесты
        System.out.println("\n📊 JDBC ТЕСТЫ:");
        benchmarkJdbc(testOwners, testCats);

        // Hibernate тесты
        System.out.println("\n📊 HIBERNATE ТЕСТЫ:");
        benchmarkHibernate(testOwners, testCats);

        // MyBatis тесты
        System.out.println("\n📊 MYBATIS ТЕСТЫ:");
        benchmarkMyBatis(testOwners, testCats);

        System.out.println("\n🎉 Бенчмарк завершен!");
    }

    private static void benchmarkJdbc(List<Owner> owners, List<Cat> cats) {
        try {
            OwnerJdbcRepository ownerRepo = new OwnerJdbcRepository();
            CatJdbcRepository catRepo = new CatJdbcRepository();

            // Очистка таблиц
            catRepo.deleteAll();
            ownerRepo.deleteAll();

            // Тест вставки
            long insertStart = System.currentTimeMillis();
            for (Owner owner : owners) {
                ownerRepo.save(owner);
            }
            for (Cat cat : cats) {
                catRepo.save(cat);
            }
            long insertTime = System.currentTimeMillis() - insertStart;

            // Тест чтения
            long selectStart = System.currentTimeMillis();
            List<Owner> allOwners = ownerRepo.getAll();
            List<Cat> allCats = catRepo.getAll();
            long selectTime = System.currentTimeMillis() - selectStart;

            System.out.println("  💾 Вставка 100 записей: " + insertTime + " мс");
            System.out.println("  📖 Чтение 100 записей: " + selectTime + " мс");
            System.out.println("  📊 Всего записей: " + (allOwners.size() + allCats.size()));

        } catch (Exception e) {
            System.err.println("  ❌ Ошибка JDBC: " + e.getMessage());
        }
    }

    private static void benchmarkHibernate(List<Owner> owners, List<Cat> cats) {
        try {
            OwnerHibernateRepository ownerRepo = new OwnerHibernateRepository();
            CatHibernateRepository catRepo = new CatHibernateRepository();

            // Очистка таблиц
            catRepo.deleteAll();
            ownerRepo.deleteAll();

            // Конвертируем в Hibernate сущности
            List<OwnerEntity> ownerEntities = convertToOwnerEntities(owners);
            List<CatEntity> catEntities = convertToCatEntities(cats);

            // Тест вставки
            long insertStart = System.currentTimeMillis();
            for (OwnerEntity owner : ownerEntities) {
                ownerRepo.save(owner);
            }
            for (CatEntity cat : catEntities) {
                catRepo.save(cat);
            }
            long insertTime = System.currentTimeMillis() - insertStart;

            // Тест чтения
            long selectStart = System.currentTimeMillis();
            List<OwnerEntity> allOwners = ownerRepo.getAll();
            List<CatEntity> allCats = catRepo.getAll();
            long selectTime = System.currentTimeMillis() - selectStart;

            System.out.println("  💾 Вставка 100 записей: " + insertTime + " мс");
            System.out.println("  📖 Чтение 100 записей: " + selectTime + " мс");
            System.out.println("  📊 Всего записей: " + (allOwners.size() + allCats.size()));

        } catch (Exception e) {
            System.err.println("  ❌ Ошибка Hibernate: " + e.getMessage());
        }
    }

    private static void benchmarkMyBatis(List<Owner> owners, List<Cat> cats) {
        try {
            OwnerMyBatisRepository ownerRepo = new OwnerMyBatisRepository();
            CatMyBatisRepository catRepo = new CatMyBatisRepository();

            // Очистка таблиц
            catRepo.deleteAll();
            ownerRepo.deleteAll();

            // Тест вставки
            long insertStart = System.currentTimeMillis();
            for (Owner owner : owners) {
                ownerRepo.save(owner);
            }
            for (Cat cat : cats) {
                catRepo.save(cat);
            }
            long insertTime = System.currentTimeMillis() - insertStart;

            // Тест чтения
            long selectStart = System.currentTimeMillis();
            List<Owner> allOwners = ownerRepo.getAll();
            List<Cat> allCats = catRepo.getAll();
            long selectTime = System.currentTimeMillis() - selectStart;

            System.out.println("  💾 Вставка 100 записей: " + insertTime + " мс");
            System.out.println("  📖 Чтение 100 записей: " + selectTime + " мс");
            System.out.println("  📊 Всего записей: " + (allOwners.size() + allCats.size()));

        } catch (Exception e) {
            System.err.println("  ❌ Ошибка MyBatis: " + e.getMessage());
        }
    }

    private static List<Owner> createTestOwners(int count) {
        List<Owner> owners = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            owners.add(new Owner(
                (long) i,
                "Владелец " + i,
                LocalDate.of(1980 + (i % 40), 1 + (i % 12), 1 + (i % 28))
            ));
        }
        return owners;
    }

    private static List<Cat> createTestCats(int count) {
        List<Cat> cats = new ArrayList<>();
        String[] breeds = {"Персидская", "Британская", "Мейн-кун", "Сиамская", "Русская голубая"};
        String[] colors = {"белый", "рыжий", "коричневый", "серый", "чёрный"};
        
        for (int i = 1; i <= count; i++) {
            cats.add(new Cat(
                (long) i,
                "Котик " + i,
                LocalDate.of(2020 + (i % 4), 1 + (i % 12), 1 + (i % 28)),
                breeds[i % breeds.length],
                colors[i % colors.length],
                (long) (1 + (i % 100)) // owner_id от 1 до 100
            ));
        }
        return cats;
    }

    private static List<OwnerEntity> convertToOwnerEntities(List<Owner> owners) {
        List<OwnerEntity> entities = new ArrayList<>();
        for (Owner owner : owners) {
            entities.add(new OwnerEntity(owner.getId(), owner.getName(), owner.getBirthDate()));
        }
        return entities;
    }

    private static List<CatEntity> convertToCatEntities(List<Cat> cats) {
        List<CatEntity> entities = new ArrayList<>();
        for (Cat cat : cats) {
            entities.add(new CatEntity(
                cat.getId(), cat.getName(), cat.getBirthDate(),
                cat.getBreed(), cat.getColor(), cat.getOwnerId()
            ));
        }
        return entities;
    }
}
