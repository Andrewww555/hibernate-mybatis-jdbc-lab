package org.example.lab.variant2;

import java.util.List;

/**
 * Интерфейс для получения дочерних сущностей по ID родительской
 * getAllByVId: здесь дочерняя сущность - CarModel, родительская - CarBrand (V=CarBrand)
 */
public interface CarModelChildRepository<T> {
    List<T> getAllByVId(long brandId);
}
