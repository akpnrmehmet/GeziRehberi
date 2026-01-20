package com.finalprojem.GeziRehberi.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "blogs")
@Data
public class Blog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    
    @Column(length = 5000) // Uzun yazı olabilir
    private String content;
    
    private String imageUrl;
    private String author; // Yazar adı
    private LocalDate createdDate = LocalDate.now(); // Oluşturulma tarihi
    
    @ManyToOne
    @JoinColumn(name = "city_id")
    private City city;
}