package org.example.lab.variant1.jdbc;

import org.example.lab.common.Repository;
import org.example.lab.common.JdbcUtils;
import org.example.lab.variant1.Street;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * JDBC репозиторий для сущности Street
 */
public class StreetJdbcRepository implements Repository<Street> {

    @Override
    public Street save(Street entity) {
        String sql = "INSERT INTO street(id, name, postal_code) VALUES(?, ?, ?)";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, entity.getId());
            ps.setString(2, entity.getName());
            ps.setInt(3, entity.getPostalCode());
            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при сохранении Street: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteById(long id) {
        String sql = "DELETE FROM street WHERE id = ?";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении Street по ID: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteByEntity(Street entity) {
        deleteById(entity.getId());
    }

    @Override
    public void deleteAll() {
        String sql = "DELETE FROM street";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении всех Street: " + e.getMessage(), e);
        }
    }

    @Override
    public Street update(Street entity) {
        String sql = "UPDATE street SET name = ?, postal_code = ? WHERE id = ?";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, entity.getName());
            ps.setInt(2, entity.getPostalCode());
            ps.setLong(3, entity.getId());
            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при обновлении Street: " + e.getMessage(), e);
        }
    }

    @Override
    public Street getById(long id) {
        String sql = "SELECT id, name, postal_code FROM street WHERE id = ?";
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
            throw new RuntimeException("Ошибка при получении Street по ID: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Street> getAll() {
        String sql = "SELECT id, name, postal_code FROM street";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<Street> result = new ArrayList<>();
            while (rs.next()) {
                result.add(mapRow(rs));
            }
            return result;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении всех Street: " + e.getMessage(), e);
        }
    }

    private Street mapRow(ResultSet rs) throws SQLException {
        Long id = rs.getLong("id");
        String name = rs.getString("name");
        Integer postalCode = rs.getInt("postal_code");
        return new Street(id, name, postalCode);
    }
}
