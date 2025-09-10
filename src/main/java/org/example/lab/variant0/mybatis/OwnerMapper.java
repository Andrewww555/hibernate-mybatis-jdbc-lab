package org.example.lab.variant0.mybatis;

import org.apache.ibatis.annotations.Mapper;
import org.example.lab.variant0.Owner;

import java.util.List;

/**
 * MyBatis маппер для сущности Owner
 */
@Mapper
public interface OwnerMapper {
    void insert(Owner owner);
    void deleteById(long id);
    void deleteAll();
    void update(Owner owner);
    Owner getById(long id);
    List<Owner> getAll();
}
