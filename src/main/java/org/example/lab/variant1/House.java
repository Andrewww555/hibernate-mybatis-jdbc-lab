package org.example.lab.variant1;

import java.time.LocalDate;

/**
 * Сущность "Дом" для варианта 1
 */
public class House {
    private Long id;
    private String name;
    private LocalDate builtDate;
    private Integer floors;
    private String buildingType; // ENUM: жилое помещение, коммерческое помещение, гараж, подсобное помещение
    private Long streetId; // FK reference

    public House() { }

    public House(Long id, String name, LocalDate builtDate, Integer floors, String buildingType, Long streetId) {
        this.id = id;
        this.name = name;
        this.builtDate = builtDate;
        this.floors = floors;
        this.buildingType = buildingType;
        this.streetId = streetId;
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

    public LocalDate getBuiltDate() {
        return builtDate;
    }

    public void setBuiltDate(LocalDate builtDate) {
        this.builtDate = builtDate;
    }

    public Integer getFloors() {
        return floors;
    }

    public void setFloors(Integer floors) {
        this.floors = floors;
    }

    public String getBuildingType() {
        return buildingType;
    }

    public void setBuildingType(String buildingType) {
        this.buildingType = buildingType;
    }

    public Long getStreetId() {
        return streetId;
    }

    public void setStreetId(Long streetId) {
        this.streetId = streetId;
    }

    @Override
    public String toString() {
        return "House{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", builtDate=" + builtDate +
                ", floors=" + floors +
                ", buildingType='" + buildingType + '\'' +
                ", streetId=" + streetId +
                '}';
    }
}
