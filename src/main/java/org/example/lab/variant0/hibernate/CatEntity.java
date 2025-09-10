package org.example.lab.variant0.hibernate;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * Hibernate сущность для таблицы cat
 */
@Entity
@Table(name = "cat")
public class CatEntity {
    @Id
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "birth_date", nullable = false)
    private LocalDate birthDate;

    @Column(nullable = false)
    private String breed;

    @Column(nullable = false)
    private String color;

    @Column(name = "owner_id", nullable = false)
    private Long ownerId;

    // Конструкторы
    public CatEntity() { }

    public CatEntity(Long id, String name, LocalDate birthDate, String breed, String color, Long ownerId) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
        this.breed = breed;
        this.color = color;
        this.ownerId = ownerId;
    }

    // Геттеры и сеттеры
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
        return "CatEntity{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", birthDate=" + birthDate +
                ", breed='" + breed + '\'' +
                ", color='" + color + '\'' +
                ", ownerId=" + ownerId +
                '}';
    }
}
