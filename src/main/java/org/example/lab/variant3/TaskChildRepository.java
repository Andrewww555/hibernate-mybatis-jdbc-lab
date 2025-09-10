package org.example.lab.variant3;

import java.util.List;

/**
 * Интерфейс для получения дочерних сущностей по ID родительской
 * getAllByVId: здесь дочерняя сущность - Task, родительская - Employee (V=Employee)
 */
public interface TaskChildRepository<T> {
    List<T> getAllByVId(long employeeId);
}
