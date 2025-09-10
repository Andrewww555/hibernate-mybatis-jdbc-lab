package org.example.lab.variant0.mybatis;

import org.apache.ibatis.session.SqlSession;
import org.example.lab.common.Repository;
import org.example.lab.variant0.Owner;

import java.util.List;

/**
 * MyBatis репозиторий для сущности Owner
 */
public class OwnerMyBatisRepository implements Repository<Owner> {

    @Override
    public Owner save(Owner entity) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            OwnerMapper mapper = session.getMapper(OwnerMapper.class);
            mapper.insert(entity);
            session.commit();
            return entity;
        }
    }

    @Override
    public void deleteById(long id) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            OwnerMapper mapper = session.getMapper(OwnerMapper.class);
            mapper.deleteById(id);
            session.commit();
        }
    }

    @Override
    public void deleteByEntity(Owner entity) {
        deleteById(entity.getId());
    }

    @Override
    public void deleteAll() {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            OwnerMapper mapper = session.getMapper(OwnerMapper.class);
            mapper.deleteAll();
            session.commit();
        }
    }

    @Override
    public Owner update(Owner entity) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            OwnerMapper mapper = session.getMapper(OwnerMapper.class);
            mapper.update(entity);
            session.commit();
            return entity;
        }
    }

    @Override
    public Owner getById(long id) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            OwnerMapper mapper = session.getMapper(OwnerMapper.class);
            return mapper.getById(id);
        }
    }

    @Override
    public List<Owner> getAll() {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            OwnerMapper mapper = session.getMapper(OwnerMapper.class);
            return mapper.getAll();
        }
    }
}
