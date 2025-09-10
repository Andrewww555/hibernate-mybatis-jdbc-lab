package org.example.lab.variant1;

import java.time.LocalDate;

/**
 * Сущность "Улица" для варианта 1
 */
public class Street {
    private Long id;
    private String name;
    private Integer postalCode;

    public Street() { }

    public Street(Long id, String name, Integer postalCode) {
        this.id = id;
        this.name = name;
        this.postalCode = postalCode;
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

    public Integer getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(Integer postalCode) {
        this.postalCode = postalCode;
    }

    @Override
    public String toString() {
        return "Street{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", postalCode=" + postalCode +
                '}';
    }
}
