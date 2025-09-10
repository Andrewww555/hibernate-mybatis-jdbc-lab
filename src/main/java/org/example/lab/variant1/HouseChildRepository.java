package org.example.lab.variant1;

import java.util.List;

/**
 * Интерфейс для получения дочерних сущностей по ID родительской
 * getAllByVId: здесь дочерняя сущность - House, родительская - Street (V=Street)
 */
public interface HouseChildRepository<T> {
    List<T> getAllByVId(long streetId);
}
