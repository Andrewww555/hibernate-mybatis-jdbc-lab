package org.example.lab.variant0;

import java.time.LocalDate;

/**
 * Сущность "Котик" для варианта 0
 */
public class Cat {
    private Long id;
    private String name;
    private LocalDate birthDate;
    private String breed;
    private String color; // keep as String to align with MySQL ENUM values in Russian
    private Long ownerId; // FK reference

    public Cat() { }

    public Cat(Long id, String name, LocalDate birthDate, String breed, String color, Long ownerId) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
        this.breed = breed;
        this.color = color;
        this.ownerId = ownerId;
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

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
    }

    @Override
    public String toString() {
        return "Cat{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", birthDate=" + birthDate +
                ", breed='" + breed + '\'' +
                ", color='" + color + '\'' +
                ", ownerId=" + ownerId +
                '}';
    }
}
