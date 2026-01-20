package com.finalprojem.GeziRehberi.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List; // List importu eklendi

@Entity
@Table(name = "places")
public class Place {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name; // Mekan Adı

    @Column(length = 1000)
    private String description;

    // İLİŞKİ: Bir mekan sadece bir şehre ait olabilir.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "city_id", nullable = false)
    private City city;
    
    @Column
    private String imageUrl;

    private double latitude;  
    private double longitude; 

    // --- YENİ EKLENEN KISIM (BURASI SORUNU ÇÖZECEK) ---
    // Bir mekana ait yorumları tutar.
    // CascadeType.ALL: Mekan silinirse yorumlar da silinsin.
    // orphanRemoval = true: Listeden çıkarılan yorum veritabanından da silinsin.
    @OneToMany(mappedBy = "place", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore // Veriyi JSON'a çevirirken sonsuz döngüye girmesin
    private List<Comment> comments;
    // --------------------------------------------------

    public Place() {
    }

    // --- GETTER & SETTER ---

    public List<Comment> getComments() {
        return comments;
    }

    public void setComments(List<Comment> comments) {
        this.comments = comments;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public City getCity() { return city; }
    public void setCity(City city) { this.city = city; }
    
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    
    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }
    
    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
}