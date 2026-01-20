package com.finalprojem.GeziRehberi.entity;

import jakarta.persistence.*;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;

@Entity
@Table(name = "cities")
public class City {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name; // Şehir adı (İstanbul)

    @Column(nullable = false)
    private Integer plateCode; // Plaka kodu (34)

    // İLİŞKİ: Bir şehrin çokça yeri olur.
    // 'mappedBy' -> Place sınıfındaki 'city' değişkenine bak demek.
    // CascadeType.ALL -> Şehir silinirse içindeki mekanlar da silinsin.
    @OneToMany(mappedBy = "city", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Place> places = new ArrayList<>();

    public City() {
    }

    public City(String name, Integer plateCode) {
        this.name = name;
        this.plateCode = plateCode;
    }

    // Getter & Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getPlateCode() { return plateCode; }
    public void setPlateCode(Integer plateCode) { this.plateCode = plateCode; }
    public List<Place> getPlaces() { return places; }
    public void setPlaces(List<Place> places) { this.places = places; }
}