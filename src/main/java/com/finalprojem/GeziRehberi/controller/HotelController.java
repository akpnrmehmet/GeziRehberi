package com.finalprojem.GeziRehberi.controller;

import com.finalprojem.GeziRehberi.entity.City;
import com.finalprojem.GeziRehberi.entity.Hotel;
import com.finalprojem.GeziRehberi.repository.CityRepository;
import com.finalprojem.GeziRehberi.service.HotelService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

@RestController
@RequestMapping("/api/hotels")
@CrossOrigin(origins = "*") // Mobil ve Web erişimi için
public class HotelController {

    private final HotelService hotelService;
    private final CityRepository cityRepository;

    public HotelController(HotelService hotelService, CityRepository cityRepository) {
        this.hotelService = hotelService;
        this.cityRepository = cityRepository;
    }

    // 1. ADIM: OTEL EKLE
    @PostMapping
    public Hotel addHotel(@RequestBody HotelRequestDto hotelRequest) {
        Hotel hotel = new Hotel();
        hotel.setName(hotelRequest.getName());
        hotel.setDescription(hotelRequest.getDescription());
        hotel.setStars(hotelRequest.getStars());
        hotel.setPhone(hotelRequest.getPhone());
        
        City city = cityRepository.findById(hotelRequest.getCityId())
                .orElseThrow(() -> new RuntimeException("Şehir bulunamadı"));
        hotel.setCity(city);

        return hotelService.saveHotel(hotel);
    }

    // 2. ADIM: RESİM YÜKLE
    @PostMapping("/{id}/image")
    public ResponseEntity<String> uploadImage(@PathVariable Long id, @RequestParam("file") MultipartFile file) throws IOException {
        String result = hotelService.uploadImage(id, file);
        return ResponseEntity.ok(result);
    }

    // --- EKSİK OLAN ARAMA METODU (YENİ EKLENDİ) ---
    // Bu metod ID metodundan ÖNCE gelmeli ki çakışma olmasın.
    @GetMapping("/search")
    public Page<Hotel> searchHotels(@RequestParam String query,
                                    @RequestParam(defaultValue = "0") int page,
                                    @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return hotelService.searchHotels(query, pageable);
    }

    // 3. ADIM: LİSTELEME VE FİLTRELEME
    @GetMapping
    public Page<Hotel> getAllHotels(@RequestParam(defaultValue = "0") int page, 
                                    @RequestParam(defaultValue = "12") int size,
                                    @RequestParam(required = false) Long cityId,
                                    @RequestParam(required = false) Integer stars) {
        Pageable pageable = PageRequest.of(page, size);
        return hotelService.filterHotels(cityId, stars, pageable);
    }

    // 4. ADIM: ID İLE GETİR (BU EN SONDA OLMALI)
    @GetMapping("/{id}")
    public Hotel getHotelById(@PathVariable Long id) {
        return hotelService.getHotelById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteHotel(@PathVariable Long id) {
        hotelService.deleteHotel(id);
    }
    
    // DTO Sınıfı
    public static class HotelRequestDto {
        private String name;
        private String description;
        private int stars;
        private String phone;
        private Long cityId;
        
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public int getStars() { return stars; }
        public void setStars(int stars) { this.stars = stars; }
        public String getPhone() { return phone; }
        public void setPhone(String phone) { this.phone = phone; }
        public Long getCityId() { return cityId; }
        public void setCityId(Long cityId) { this.cityId = cityId; }
    }
}