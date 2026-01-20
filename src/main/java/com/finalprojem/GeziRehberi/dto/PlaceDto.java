package com.finalprojem.GeziRehberi.dto;

public class PlaceDto {
    private String name;
    private String description;
    private Long cityId;
    private double latitude;
    private double longitude;
    
    // Getter & Setter'ları eklemeyi unutma!

    public PlaceDto() {
    }

    // --- MANUEL GETTER VE SETTERLAR ---
    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }
    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getCityId() {
        return cityId;
    }

    public void setCityId(Long cityId) {
        this.cityId = cityId;
    }
}