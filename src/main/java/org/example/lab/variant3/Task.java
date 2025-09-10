package org.example.lab.variant3;

import java.time.LocalDate;

/**
 * Сущность "Задача" для варианта 3
 */
public class Task {
    private Long id;
    private String name;
    private LocalDate deadline;
    private Integer description; // По спецификации: Int (не String!)
    private String taskType; // ENUM: новый функционал, ошибка, улучшение, аналитика
    private Long employeeId; // FK reference

    public Task() { }

    public Task(Long id, String name, LocalDate deadline, Integer description, String taskType, Long employeeId) {
        this.id = id;
        this.name = name;
        this.deadline = deadline;
        this.description = description;
        this.taskType = taskType;
        this.employeeId = employeeId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public Integer getDescription() {
        return description;
    }

    public void setDescription(Integer description) {
        this.description = description;
    }

    public String getTaskType() {
        return taskType;
    }

    public void setTaskType(String taskType) {
        this.taskType = taskType;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    @Override
    public String toString() {
        return "Task{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", deadline=" + deadline +
                ", description=" + description +
                ", taskType='" + taskType + '\'' +
                ", employeeId=" + employeeId +
                '}';
    }
}
