package org.example.lab.variant0.mybatis;

import org.apache.ibatis.session.SqlSession;
import org.example.lab.common.Repository;
import org.example.lab.variant0.Cat;
import org.example.lab.variant0.CatChildRepository;

import java.util.List;

/**
 * MyBatis репозиторий для сущности Cat
 */
public class CatMyBatisRepository implements Repository<Cat>, CatChildRepository<Cat> {

    @Override
    public Cat save(Cat entity) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            CatMapper mapper = session.getMapper(CatMapper.class);
            mapper.insert(entity);
            session.commit();
            return entity;
        }
    }

    @Override
    public void deleteById(long id) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            CatMapper mapper = session.getMapper(CatMapper.class);
            mapper.deleteById(id);
            session.commit();
        }
    }

    @Override
    public void deleteByEntity(Cat entity) {
        deleteById(entity.getId());
    }

    @Override
    public void deleteAll() {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            CatMapper mapper = session.getMapper(CatMapper.class);
            mapper.deleteAll();
            session.commit();
        }
    }

    @Override
    public Cat update(Cat entity) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            CatMapper mapper = session.getMapper(CatMapper.class);
            mapper.update(entity);
            session.commit();
            return entity;
        }
    }

    @Override
    public Cat getById(long id) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            CatMapper mapper = session.getMapper(CatMapper.class);
            return mapper.getById(id);
        }
    }

    @Override
    public List<Cat> getAll() {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            CatMapper mapper = session.getMapper(CatMapper.class);
            return mapper.getAll();
        }
    }

    @Override
    public List<Cat> getAllByVId(long ownerId) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            CatMapper mapper = session.getMapper(CatMapper.class);
            return mapper.getAllByOwnerId(ownerId);
        }
    }
}
