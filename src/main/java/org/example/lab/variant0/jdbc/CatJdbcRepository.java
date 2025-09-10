package org.example.lab.variant0.jdbc;

import org.example.lab.common.Repository;
import org.example.lab.common.JdbcUtils;
import org.example.lab.variant0.Cat;
import org.example.lab.variant0.CatChildRepository;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * JDBC репозиторий для сущности Cat
 */
public class CatJdbcRepository implements Repository<Cat>, CatChildRepository<Cat> {

    @Override
    public Cat save(Cat entity) {
        String sql = "INSERT INTO cat(id, name, birth_date, breed, color, owner_id) VALUES(?, ?, ?, ?, ?, ?)";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, entity.getId());
            ps.setString(2, entity.getName());
            ps.setDate(3, Date.valueOf(entity.getBirthDate()));
            ps.setString(4, entity.getBreed());
            ps.setString(5, entity.getColor());
            ps.setLong(6, entity.getOwnerId());
            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при сохранении Cat: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteById(long id) {
        String sql = "DELETE FROM cat WHERE id = ?";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении Cat по ID: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteByEntity(Cat entity) {
        deleteById(entity.getId());
    }

    @Override
    public void deleteAll() {
        String sql = "DELETE FROM cat";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении всех Cat: " + e.getMessage(), e);
        }
    }

    @Override
    public Cat update(Cat entity) {
        String sql = "UPDATE cat SET name = ?, birth_date = ?, breed = ?, color = ?, owner_id = ? WHERE id = ?";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, entity.getName());
            ps.setDate(2, Date.valueOf(entity.getBirthDate()));
            ps.setString(3, entity.getBreed());
            ps.setString(4, entity.getColor());
            ps.setLong(5, entity.getOwnerId());
            ps.setLong(6, entity.getId());
            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при обновлении Cat: " + e.getMessage(), e);
        }
    }

    @Override
    public Cat getById(long id) {
        String sql = "SELECT id, name, birth_date, breed, color, owner_id FROM cat WHERE id = ?";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
                return null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении Cat по ID: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Cat> getAll() {
        String sql = "SELECT id, name, birth_date, breed, color, owner_id FROM cat";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<Cat> result = new ArrayList<>();
            while (rs.next()) {
                result.add(mapRow(rs));
            }
            return result;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении всех Cat: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Cat> getAllByVId(long ownerId) {
        String sql = "SELECT id, name, birth_date, breed, color, owner_id FROM cat WHERE owner_id = ?";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, ownerId);
            try (ResultSet rs = ps.executeQuery()) {
                List<Cat> result = new ArrayList<>();
                while (rs.next()) {
                    result.add(mapRow(rs));
                }
                return result;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении Cat по Owner ID: " + e.getMessage(), e);
        }
    }

    private Cat mapRow(ResultSet rs) throws SQLException {
        Long id = rs.getLong("id");
        String name = rs.getString("name");
        LocalDate birthDate = rs.getDate("birth_date").toLocalDate();
        String breed = rs.getString("breed");
        String color = rs.getString("color");
        Long ownerId = rs.getLong("owner_id");
        return new Cat(id, name, birthDate, breed, color, ownerId);
    }
}
