package org.example.lab.variant2;

/**
 * Сущность "Модель автомобиля" для варианта 2
 */
public class CarModel {
    private Long id;
    private String name;
    private Integer length;
    private Integer width;
    private String bodyType; // ENUM: седан, хэтчбек, универсал, купе, пикап, родстер
    private Long brandId; // FK reference

    public CarModel() { }

    public CarModel(Long id, String name, Integer length, Integer width, String bodyType, Long brandId) {
        this.id = id;
        this.name = name;
        this.length = length;
        this.width = width;
        this.bodyType = bodyType;
        this.brandId = brandId;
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

    public Integer getLength() {
        return length;
    }

    public void setLength(Integer length) {
        this.length = length;
    }

    public Integer getWidth() {
        return width;
    }

    public void setWidth(Integer width) {
        this.width = width;
    }

    public String getBodyType() {
        return bodyType;
    }

    public void setBodyType(String bodyType) {
        this.bodyType = bodyType;
    }

    public Long getBrandId() {
        return brandId;
    }

    public void setBrandId(Long brandId) {
        this.brandId = brandId;
    }

    @Override
    public String toString() {
        return "CarModel{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", length=" + length +
                ", width=" + width +
                ", bodyType='" + bodyType + '\'' +
                ", brandId=" + brandId +
                '}';
    }
}
