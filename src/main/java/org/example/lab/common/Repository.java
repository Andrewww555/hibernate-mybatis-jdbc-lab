package org.example.lab.common;

import java.util.List;

/**
 * Общий интерфейс репозитория для CRUD операций
 * @param <T> тип сущности
 */
public interface Repository<T> {
    T save(T entity);
    void deleteById(long id);
    void deleteByEntity(T entity);
    void deleteAll();
    T update(T entity);
    T getById(long id);
    List<T> getAll();
}
