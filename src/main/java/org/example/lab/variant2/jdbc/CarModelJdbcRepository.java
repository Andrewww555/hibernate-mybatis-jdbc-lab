package org.example.lab.variant2.jdbc;

import org.example.lab.common.Repository;
import org.example.lab.common.JdbcUtils;
import org.example.lab.variant2.CarModel;
import org.example.lab.variant2.CarModelChildRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * JDBC репозиторий для сущности CarModel
 */
public class CarModelJdbcRepository implements Repository<CarModel>, CarModelChildRepository<CarModel> {

    @Override
    public CarModel save(CarModel entity) {
        String sql = "INSERT INTO car_model(id, name, length, width, body_type, brand_id) VALUES(?, ?, ?, ?, ?, ?)";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, entity.getId());
            ps.setString(2, entity.getName());
            ps.setInt(3, entity.getLength());
            ps.setInt(4, entity.getWidth());
            ps.setString(5, entity.getBodyType());
            ps.setLong(6, entity.getBrandId());
            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при сохранении CarModel: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteById(long id) {
        String sql = "DELETE FROM car_model WHERE id = ?";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении CarModel по ID: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteByEntity(CarModel entity) {
        deleteById(entity.getId());
    }

    @Override
    public void deleteAll() {
        String sql = "DELETE FROM car_model";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении всех CarModel: " + e.getMessage(), e);
        }
    }

    @Override
    public CarModel update(CarModel entity) {
        String sql = "UPDATE car_model SET name = ?, length = ?, width = ?, body_type = ?, brand_id = ? WHERE id = ?";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, entity.getName());
            ps.setInt(2, entity.getLength());
            ps.setInt(3, entity.getWidth());
            ps.setString(4, entity.getBodyType());
            ps.setLong(5, entity.getBrandId());
            ps.setLong(6, entity.getId());
            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при обновлении CarModel: " + e.getMessage(), e);
        }
    }

    @Override
    public CarModel getById(long id) {
        String sql = "SELECT id, name, length, width, body_type, brand_id FROM car_model WHERE id = ?";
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
            throw new RuntimeException("Ошибка при получении CarModel по ID: " + e.getMessage(), e);
        }
    }

    @Override
    public List<CarModel> getAll() {
        String sql = "SELECT id, name, length, width, body_type, brand_id FROM car_model";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<CarModel> result = new ArrayList<>();
            while (rs.next()) {
                result.add(mapRow(rs));
            }
            return result;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении всех CarModel: " + e.getMessage(), e);
        }
    }

    @Override
    public List<CarModel> getAllByVId(long brandId) {
        String sql = "SELECT id, name, length, width, body_type, brand_id FROM car_model WHERE brand_id = ?";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, brandId);
            try (ResultSet rs = ps.executeQuery()) {
                List<CarModel> result = new ArrayList<>();
                while (rs.next()) {
                    result.add(mapRow(rs));
                }
                return result;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении CarModel по Brand ID: " + e.getMessage(), e);
        }
    }

    private CarModel mapRow(ResultSet rs) throws SQLException {
        Long id = rs.getLong("id");
        String name = rs.getString("name");
        Integer length = rs.getInt("length");
        Integer width = rs.getInt("width");
        String bodyType = rs.getString("body_type");
        Long brandId = rs.getLong("brand_id");
        return new CarModel(id, name, length, width, bodyType, brandId);
    }
}
