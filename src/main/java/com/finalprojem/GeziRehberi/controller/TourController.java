package com.finalprojem.GeziRehberi.controller;

import com.finalprojem.GeziRehberi.entity.Tour;
import com.finalprojem.GeziRehberi.service.TourService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/tours")
public class TourController {

    private final TourService tourService;

    public TourController(TourService tourService) {
        this.tourService = tourService;
    }

    // --- LİSTELEME ---
    @GetMapping
    public List<Tour> getAllTours() { return tourService.getAllTours(); }

    @GetMapping("/{id}")
    public Tour getTourById(@PathVariable Long id) { return tourService.getTourById(id); }

    // --- 1. ADIM: TUR BİLGİLERİNİ EKLE (JSON) ---
    @PostMapping
    public Tour createTour(@RequestBody TourRequestDto tourDto) {
        Tour tour = new Tour();
        tour.setTitle(tourDto.getTitle());
        tour.setDescription(tourDto.getDescription());
        tour.setPrice(tourDto.getPrice());
        tour.setDuration(tourDto.getDuration());
        tour.setLocation(tourDto.getLocation());
        
        return tourService.saveTour(tour);
    }
    
    // --- 2. ADIM: RESİM YÜKLE ---
    @PostMapping("/{id}/image")
    public ResponseEntity<String> uploadImage(@PathVariable Long id, @RequestParam("file") MultipartFile file) throws IOException {
        // Service içindeki uploadImage metodunu çağırıyoruz
        String result = tourService.uploadImage(id, file);
        return ResponseEntity.ok(result);
    }

    // --- SİLME ---
    @DeleteMapping("/{id}")
    public void deleteTour(@PathVariable Long id) { tourService.deleteTour(id); }
    
    // --- GÜNCELLEME ---
    @PutMapping("/{id}")
    public Tour updateTour(@PathVariable Long id, @RequestBody Tour tourDetails) {
        Tour tour = tourService.getTourById(id);
        
        tour.setTitle(tourDetails.getTitle());
        tour.setDescription(tourDetails.getDescription());
        tour.setPrice(tourDetails.getPrice());
        tour.setDuration(tourDetails.getDuration());
        tour.setLocation(tourDetails.getLocation());
        
        // Eğer yeni resim yolu geldiyse güncelle
        if(tourDetails.getImageUrl() != null) {
            tour.setImageUrl(tourDetails.getImageUrl());
        }
        
        return tourService.saveTour(tour);
    }

    // DTO Sınıfı (Veri Transferi İçin)
    public static class TourRequestDto {
        private String title;
        private String description;
        private Double price;
        private String duration;
        private String location;

        // Getter-Setter
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public Double getPrice() { return price; }
        public void setPrice(Double price) { this.price = price; }
        public String getDuration() { return duration; }
        public void setDuration(String duration) { this.duration = duration; }
        public String getLocation() { return location; }
        public void setLocation(String location) { this.location = location; }
    }
}