package org.example.lab.variant3.jdbc;

import org.example.lab.common.Repository;
import org.example.lab.common.JdbcUtils;
import org.example.lab.variant3.Employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * JDBC репозиторий для сущности Employee
 */
public class EmployeeJdbcRepository implements Repository<Employee> {

    @Override
    public Employee save(Employee entity) {
        String sql = "INSERT INTO employee(id, name, birth_date) VALUES(?, ?, ?)";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, entity.getId());
            ps.setString(2, entity.getName());
            ps.setInt(3, entity.getBirthDate()); // birth_date как INT!
            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при сохранении Employee: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteById(long id) {
        String sql = "DELETE FROM employee WHERE id = ?";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении Employee по ID: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteByEntity(Employee entity) {
        deleteById(entity.getId());
    }

    @Override
    public void deleteAll() {
        String sql = "DELETE FROM employee";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении всех Employee: " + e.getMessage(), e);
        }
    }

    @Override
    public Employee update(Employee entity) {
        String sql = "UPDATE employee SET name = ?, birth_date = ? WHERE id = ?";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, entity.getName());
            ps.setInt(2, entity.getBirthDate()); // birth_date как INT!
            ps.setLong(3, entity.getId());
            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при обновлении Employee: " + e.getMessage(), e);
        }
    }

    @Override
    public Employee getById(long id) {
        String sql = "SELECT id, name, birth_date FROM employee WHERE id = ?";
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
            throw new RuntimeException("Ошибка при получении Employee по ID: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Employee> getAll() {
        String sql = "SELECT id, name, birth_date FROM employee";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<Employee> result = new ArrayList<>();
            while (rs.next()) {
                result.add(mapRow(rs));
            }
            return result;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении всех Employee: " + e.getMessage(), e);
        }
    }

    private Employee mapRow(ResultSet rs) throws SQLException {
        Long id = rs.getLong("id");
        String name = rs.getString("name");
        Integer birthDate = rs.getInt("birth_date"); // birth_date как INT!
        return new Employee(id, name, birthDate);
    }
}
