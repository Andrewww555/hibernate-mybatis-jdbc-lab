package org.example.lab.variant1.jdbc;

import org.example.lab.common.Repository;
import org.example.lab.common.JdbcUtils;
import org.example.lab.variant1.House;
import org.example.lab.variant1.HouseChildRepository;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * JDBC репозиторий для сущности House
 */
public class HouseJdbcRepository implements Repository<House>, HouseChildRepository<House> {

    @Override
    public House save(House entity) {
        String sql = "INSERT INTO house(id, name, built_date, floors, building_type, street_id) VALUES(?, ?, ?, ?, ?, ?)";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, entity.getId());
            ps.setString(2, entity.getName());
            ps.setDate(3, Date.valueOf(entity.getBuiltDate()));
            ps.setInt(4, entity.getFloors());
            ps.setString(5, entity.getBuildingType());
            ps.setLong(6, entity.getStreetId());
            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при сохранении House: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteById(long id) {
        String sql = "DELETE FROM house WHERE id = ?";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении House по ID: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteByEntity(House entity) {
        deleteById(entity.getId());
    }

    @Override
    public void deleteAll() {
        String sql = "DELETE FROM house";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении всех House: " + e.getMessage(), e);
        }
    }

    @Override
    public House update(House entity) {
        String sql = "UPDATE house SET name = ?, built_date = ?, floors = ?, building_type = ?, street_id = ? WHERE id = ?";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, entity.getName());
            ps.setDate(2, Date.valueOf(entity.getBuiltDate()));
            ps.setInt(3, entity.getFloors());
            ps.setString(4, entity.getBuildingType());
            ps.setLong(5, entity.getStreetId());
            ps.setLong(6, entity.getId());
            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при обновлении House: " + e.getMessage(), e);
        }
    }

    @Override
    public House getById(long id) {
        String sql = "SELECT id, name, built_date, floors, building_type, street_id FROM house WHERE id = ?";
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
            throw new RuntimeException("Ошибка при получении House по ID: " + e.getMessage(), e);
        }
    }

    @Override
    public List<House> getAll() {
        String sql = "SELECT id, name, built_date, floors, building_type, street_id FROM house";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<House> result = new ArrayList<>();
            while (rs.next()) {
                result.add(mapRow(rs));
            }
            return result;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении всех House: " + e.getMessage(), e);
        }
    }

    @Override
    public List<House> getAllByVId(long streetId) {
        String sql = "SELECT id, name, built_date, floors, building_type, street_id FROM house WHERE street_id = ?";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, streetId);
            try (ResultSet rs = ps.executeQuery()) {
                List<House> result = new ArrayList<>();
                while (rs.next()) {
                    result.add(mapRow(rs));
                }
                return result;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении House по Street ID: " + e.getMessage(), e);
        }
    }

    private House mapRow(ResultSet rs) throws SQLException {
        Long id = rs.getLong("id");
        String name = rs.getString("name");
        LocalDate builtDate = rs.getDate("built_date").toLocalDate();
        Integer floors = rs.getInt("floors");
        String buildingType = rs.getString("building_type");
        Long streetId = rs.getLong("street_id");
        return new House(id, name, builtDate, floors, buildingType, streetId);
    }
}
