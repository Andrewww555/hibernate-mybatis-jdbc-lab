package org.example.lab.variant2.jdbc;

import org.example.lab.common.Repository;
import org.example.lab.common.JdbcUtils;
import org.example.lab.variant2.CarBrand;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * JDBC репозиторий для сущности CarBrand
 */
public class CarBrandJdbcRepository implements Repository<CarBrand> {

    @Override
    public CarBrand save(CarBrand entity) {
        String sql = "INSERT INTO car_brand(id, name, founded_date) VALUES(?, ?, ?)";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, entity.getId());
            ps.setString(2, entity.getName());
            ps.setDate(3, Date.valueOf(entity.getFoundedDate()));
            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при сохранении CarBrand: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteById(long id) {
        String sql = "DELETE FROM car_brand WHERE id = ?";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении CarBrand по ID: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteByEntity(CarBrand entity) {
        deleteById(entity.getId());
    }

    @Override
    public void deleteAll() {
        String sql = "DELETE FROM car_brand";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении всех CarBrand: " + e.getMessage(), e);
        }
    }

    @Override
    public CarBrand update(CarBrand entity) {
        String sql = "UPDATE car_brand SET name = ?, founded_date = ? WHERE id = ?";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, entity.getName());
            ps.setDate(2, Date.valueOf(entity.getFoundedDate()));
            ps.setLong(3, entity.getId());
            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при обновлении CarBrand: " + e.getMessage(), e);
        }
    }

    @Override
    public CarBrand getById(long id) {
        String sql = "SELECT id, name, founded_date FROM car_brand WHERE id = ?";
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
            throw new RuntimeException("Ошибка при получении CarBrand по ID: " + e.getMessage(), e);
        }
    }

    @Override
    public List<CarBrand> getAll() {
        String sql = "SELECT id, name, founded_date FROM car_brand";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<CarBrand> result = new ArrayList<>();
            while (rs.next()) {
                result.add(mapRow(rs));
            }
            return result;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении всех CarBrand: " + e.getMessage(), e);
        }
    }

    private CarBrand mapRow(ResultSet rs) throws SQLException {
        Long id = rs.getLong("id");
        String name = rs.getString("name");
        LocalDate foundedDate = rs.getDate("founded_date").toLocalDate();
        return new CarBrand(id, name, foundedDate);
    }
}
