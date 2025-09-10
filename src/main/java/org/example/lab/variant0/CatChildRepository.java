package org.example.lab.variant0;

import java.util.List;

/**
 * Интерфейс для получения дочерних сущностей по ID родительской
 * getAllByVId: здесь дочерняя сущность - Cat, родительская - Owner (V=Owner)
 */
public interface CatChildRepository<T> {
    List<T> getAllByVId(long ownerId);
}
