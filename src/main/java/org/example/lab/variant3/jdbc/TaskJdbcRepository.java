package org.example.lab.variant3.jdbc;

import org.example.lab.common.Repository;
import org.example.lab.common.JdbcUtils;
import org.example.lab.variant3.Task;
import org.example.lab.variant3.TaskChildRepository;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * JDBC репозиторий для сущности Task
 */
public class TaskJdbcRepository implements Repository<Task>, TaskChildRepository<Task> {

    @Override
    public Task save(Task entity) {
        String sql = "INSERT INTO task(id, name, deadline, description, task_type, employee_id) VALUES(?, ?, ?, ?, ?, ?)";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, entity.getId());
            ps.setString(2, entity.getName());
            ps.setDate(3, Date.valueOf(entity.getDeadline()));
            ps.setInt(4, entity.getDescription()); // description как INT!
            ps.setString(5, entity.getTaskType());
            ps.setLong(6, entity.getEmployeeId());
            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при сохранении Task: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteById(long id) {
        String sql = "DELETE FROM task WHERE id = ?";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении Task по ID: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteByEntity(Task entity) {
        deleteById(entity.getId());
    }

    @Override
    public void deleteAll() {
        String sql = "DELETE FROM task";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении всех Task: " + e.getMessage(), e);
        }
    }

    @Override
    public Task update(Task entity) {
        String sql = "UPDATE task SET name = ?, deadline = ?, description = ?, task_type = ?, employee_id = ? WHERE id = ?";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, entity.getName());
            ps.setDate(2, Date.valueOf(entity.getDeadline()));
            ps.setInt(3, entity.getDescription()); // description как INT!
            ps.setString(4, entity.getTaskType());
            ps.setLong(5, entity.getEmployeeId());
            ps.setLong(6, entity.getId());
            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при обновлении Task: " + e.getMessage(), e);
        }
    }

    @Override
    public Task getById(long id) {
        String sql = "SELECT id, name, deadline, description, task_type, employee_id FROM task WHERE id = ?";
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
            throw new RuntimeException("Ошибка при получении Task по ID: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Task> getAll() {
        String sql = "SELECT id, name, deadline, description, task_type, employee_id FROM task";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<Task> result = new ArrayList<>();
            while (rs.next()) {
                result.add(mapRow(rs));
            }
            return result;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении всех Task: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Task> getAllByVId(long employeeId) {
        String sql = "SELECT id, name, deadline, description, task_type, employee_id FROM task WHERE employee_id = ?";
        try (Connection c = JdbcUtils.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, employeeId);
            try (ResultSet rs = ps.executeQuery()) {
                List<Task> result = new ArrayList<>();
                while (rs.next()) {
                    result.add(mapRow(rs));
                }
                return result;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении Task по Employee ID: " + e.getMessage(), e);
        }
    }

    private Task mapRow(ResultSet rs) throws SQLException {
        Long id = rs.getLong("id");
        String name = rs.getString("name");
        LocalDate deadline = rs.getDate("deadline").toLocalDate();
        Integer description = rs.getInt("description"); // description как INT!
        String taskType = rs.getString("task_type");
        Long employeeId = rs.getLong("employee_id");
        return new Task(id, name, deadline, description, taskType, employeeId);
    }
}
