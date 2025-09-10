package org.example.lab.variant2;

import java.time.LocalDate;

/**
 * Сущность "Марка автомобиля" для варианта 2
 */
public class CarBrand {
    private Long id;
    private String name;
    private LocalDate foundedDate;

    public CarBrand() { }

    public CarBrand(Long id, String name, LocalDate foundedDate) {
        this.id = id;
        this.name = name;
        this.foundedDate = foundedDate;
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

    public LocalDate getFoundedDate() {
        return foundedDate;
    }

    public void setFoundedDate(LocalDate foundedDate) {
        this.foundedDate = foundedDate;
    }

    @Override
    public String toString() {
        return "CarBrand{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", foundedDate=" + foundedDate +
                '}';
    }
}
