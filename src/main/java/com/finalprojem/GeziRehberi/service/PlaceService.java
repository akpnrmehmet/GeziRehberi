package com.finalprojem.GeziRehberi.service;

import com.finalprojem.GeziRehberi.dto.PlaceDto;
import com.finalprojem.GeziRehberi.entity.City;
import com.finalprojem.GeziRehberi.entity.Place;
import com.finalprojem.GeziRehberi.repository.CityRepository;
import com.finalprojem.GeziRehberi.repository.PlaceRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class PlaceService {

    private final PlaceRepository placeRepository;
    private final CityRepository cityRepository; // Şehri bulmak için buna ihtiyacımız var
    private final String UPLOAD_DIR = "uploads/";

    public PlaceService(PlaceRepository placeRepository, CityRepository cityRepository) {
        this.placeRepository = placeRepository;
        this.cityRepository = cityRepository;
    }

    public Place createPlace(PlaceDto placeDto) {
        // 1. Önce ID'si verilen şehir gerçekten var mı diye bakıyoruz.
        City city = cityRepository.findById(placeDto.getCityId())
                .orElseThrow(() -> new RuntimeException("Şehir bulunamadı! ID: " + placeDto.getCityId()));

        // 2. Mekan nesnesini oluşturuyoruz
        Place place = new Place();
        place.setName(placeDto.getName());
        place.setDescription(placeDto.getDescription());
        place.setLatitude(placeDto.getLatitude());
        place.setLongitude(placeDto.getLongitude());
        
        // 3. İLİŞKİ KURMA: Bulduğumuz şehri mekana atıyoruz.
        place.setCity(city);

        placeRepository.save(place);
        return placeRepository.save(place);
    }
    public String uploadImage(Long placeId, MultipartFile file) throws IOException {
        // 1. Mekan var mı kontrol et
        Place place = placeRepository.findById(placeId)
                .orElseThrow(() -> new RuntimeException("Mekan bulunamadı! ID: " + placeId));

        // 2. Klasör yoksa oluştur
        Path uploadPath = Paths.get(UPLOAD_DIR);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        // 3. Dosya ismini benzersiz yap (Aynı isimli dosyalar çakışmasın diye UUID kullanıyoruz)
        // Örn: galata.jpg -> 550e8400-e29b..._galata.jpg olacak
        String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
        
        // 4. Dosyayı hedefe kopyala
        Path filePath = uploadPath.resolve(fileName);
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        // 5. Veritabanına dosya yolunu kaydet
        place.setImageUrl(fileName);
        placeRepository.save(place);

        return "Resim başarıyla yüklendi: " + fileName;
    }
    
    
 // ... Eski metodların altına ekle ...

    // --- ARAMA VE LİSTELEME (SAYFALAMA İLE) ---
    
    // Tüm mekanları sayfa sayfa getir (Örn: 1. sayfadaki 10 mekan)
    public Page<Place> getAllPlaces(Pageable pageable) {
        return placeRepository.findAll(pageable);
    }

    // Arama yap
    public Page<Place> searchPlaces(String keyword, Pageable pageable) {
        return placeRepository.findByNameContainingIgnoreCase(keyword, pageable);
    }

    // --- ADMIN İŞLEMLERİ (GÜNCELLEME VE SİLME) ---

    // Mekan Silme
    public void deletePlace(Long id) {
        // Önce var mı diye bak, yoksa hata ver
        if (!placeRepository.existsById(id)) {
            throw new RuntimeException("Silinecek mekan bulunamadı!");
        }
        placeRepository.deleteById(id);
    }

    // Mekan Güncelleme (Sadece ismini ve açıklamasını değiştirelim şimdilik)
    public Place updatePlace(Long id, PlaceDto placeDto) {
        Place place = placeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mekan bulunamadı!"));

        // 1. Temel bilgileri güncelle
        place.setName(placeDto.getName());
        place.setDescription(placeDto.getDescription());
        place.setLatitude(placeDto.getLatitude());   // ARTIK KOORDİNATLAR DA GÜNCELLENECEK
        place.setLongitude(placeDto.getLongitude()); // ARTIK KOORDİNATLAR DA GÜNCELLENECEK

        // 2. Şehir değiştiyse onu da güncelle
        if (placeDto.getCityId() != null) {
            City newCity = cityRepository.findById(placeDto.getCityId())
                    .orElseThrow(() -> new RuntimeException("Şehir bulunamadı!"));
            place.setCity(newCity);
        }
        
        return placeRepository.save(place);
    }
    
 // Tek bir mekanı ID ile getirme metodu
    public Place getPlaceById(Long id) {
        return placeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mekan bulunamadı! ID: " + id));
    }
    
    
 // Filtreleme Metodu
    public Page<Place> filterPlaces(Long cityId, Pageable pageable) {
        if (cityId != null) {
            return placeRepository.findByCityId(cityId, pageable);
        }
        return placeRepository.findAll(pageable);
    }
    
}