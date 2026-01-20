package com.finalprojem.GeziRehberi.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; // Bu import önemli

@Entity
@Table(name = "comments")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String content;

    private LocalDateTime createdDate = LocalDateTime.now();

    // --- DÜZELTİLEN KISIM BAŞLANGIÇ ---
    // Kullanıcı detaylarını çekerken şifresini ve tekrar yorum listesini getirmesin diye bunları engelliyoruz.
    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties({"password", "comments", "roles", "authorities", "hibernateLazyInitializer"}) 
    private User user;
    // --- DÜZELTİLEN KISIM BİTİŞ ---

    @ManyToOne
    @JoinColumn(name = "place_id")
    @JsonIgnore
    private Place place;

    private int score = 5;

    // Getter ve Setter'lar (Aynen kalabilir)...
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public Place getPlace() { return place; }
    public void setPlace(Place place) { this.place = place; }
    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
}