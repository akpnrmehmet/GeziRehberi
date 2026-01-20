package com.finalprojem.GeziRehberi.dto;

public class CityDto {
    private String name;
    private int plateCode;

    public CityDto() {
    }

    // --- MANUEL GETTER VE SETTERLAR ---
    // Bu metodlar olmazsa Service katmanı veriyi okuyamaz!

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPlateCode() {
        return plateCode;
    }

    public void setPlateCode(int plateCode) {
        this.plateCode = plateCode;
    }
}