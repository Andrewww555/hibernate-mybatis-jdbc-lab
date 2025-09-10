package org.example.lab.variant3;

/**
 * Сущность "Сотрудник" для варианта 3
 */
public class Employee {
    private Long id;
    private String name;
    private Integer birthDate; // По спецификации: Int (не Date!)

    public Employee() { }

    public Employee(Long id, String name, Integer birthDate) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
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

    public Integer getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Integer birthDate) {
        this.birthDate = birthDate;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", birthDate=" + birthDate +
                '}';
    }
}
