package com.finalprojem.GeziRehberi.controller;

import com.finalprojem.GeziRehberi.dto.PlaceDto;
import com.finalprojem.GeziRehberi.entity.Place;
import com.finalprojem.GeziRehberi.service.PlaceService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize; // Yetki kontrolü için

@RestController
@RequestMapping("/api/places")
public class PlaceController {

    private final PlaceService placeService;

    public PlaceController(PlaceService placeService) {
        this.placeService = placeService;
    }

    @PostMapping("/add")
    public Place addPlace(@RequestBody PlaceDto placeDto) {
        return placeService.createPlace(placeDto);
    }
    @PostMapping("/{id}/image")
    public String uploadImage(@PathVariable Long id, @RequestParam("file") MultipartFile file) throws IOException {
        return placeService.uploadImage(id, file);
    }
    
    @GetMapping
    public Page<Place> getAllPlaces(@RequestParam(defaultValue = "0") int page, 
                                    @RequestParam(defaultValue = "12") int size,
                                    @RequestParam(required = false) Long cityId) { // cityId opsiyonel
        
        Pageable pageable = PageRequest.of(page, size);
        return placeService.filterPlaces(cityId, pageable);
    }

    // 2. Arama Yap
    // Kullanımı: /api/places/search?query=Galata&page=0&size=10
    @GetMapping("/search")
    public Page<Place> searchPlaces(@RequestParam String query, Pageable pageable) {
        return placeService.searchPlaces(query, pageable);
    }

    // 3. Mekan Sil (SADECE ADMIN)
    // SecurityConfig'de .hasRole("ADMIN") demiştik ama burada da annotation ile sağlamlaştırabiliriz.
    @DeleteMapping("/{id}")
    public String deletePlace(@PathVariable Long id) {
        placeService.deletePlace(id);
        return "Mekan başarıyla silindi.";
    }

    // 4. Mekan Güncelle (SADECE ADMIN)
    @PutMapping("/{id}")
    public Place updatePlace(@PathVariable Long id, @RequestBody PlaceDto placeDto) {
        return placeService.updatePlace(id, placeDto);
    }
    
 // Tek bir mekanı ID ile getirme
    @GetMapping("/{id}")
    public Place getPlaceById(@PathVariable Long id) {
        return placeService.getPlaceById(id);
    }
}