package com.finalprojem.GeziRehberi.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "hotels")
@Data
public class Hotel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; // Otel Adı
    
    @Column(length = 1000)
    private String description; // Açıklama
    
    private Integer stars; // Yıldız Sayısı (1-5 arası)
    private String phone; // Telefon Numarası
    private String imageUrl; // Resim

    // İlişki: Bir otel bir şehirde bulunur
    @ManyToOne
    @JoinColumn(name = "city_id")
    @JsonIgnoreProperties("places") // Şehri çekerken mekanları tekrar çekip döngüye girmesin
    private City city;
}