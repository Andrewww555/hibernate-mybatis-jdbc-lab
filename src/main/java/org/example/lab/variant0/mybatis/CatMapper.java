package org.example.lab.variant0.mybatis;

import org.apache.ibatis.annotations.Mapper;
import org.example.lab.variant0.Cat;

import java.util.List;

/**
 * MyBatis маппер для сущности Cat
 */
@Mapper
public interface CatMapper {
    void insert(Cat cat);
    void deleteById(long id);
    void deleteAll();
    void update(Cat cat);
    Cat getById(long id);
    List<Cat> getAll();
    List<Cat> getAllByOwnerId(long ownerId);
}
