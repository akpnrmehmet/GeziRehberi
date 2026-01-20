package com.finalprojem.GeziRehberi.service;

import com.finalprojem.GeziRehberi.entity.Hotel;
import com.finalprojem.GeziRehberi.repository.HotelRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

@Service
public class HotelService {

    private final HotelRepository hotelRepository;

    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    public Page<Hotel> getAllHotels(Pageable pageable) {
        return hotelRepository.findAll(pageable);
    }

    //public List<Hotel> getHotelsByCity(Long cityId) {
      //  return hotelRepository.findByCityId(cityId);
    //}

    public Hotel saveHotel(Hotel hotel) {
        return hotelRepository.save(hotel);
    }
    
    public void deleteHotel(Long id) {
        hotelRepository.deleteById(id);
    }
    
 // --- EKLENEN KISIM 1: ID ile Otel Getir ---
    public Hotel getHotelById(Long id) {
        return hotelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Otel bulunamadı! ID: " + id));
    }

    // --- EKLENEN KISIM 2: Otel Güncelle ---
    public Hotel updateHotel(Long id, Hotel guncelBilgiler) {
        Hotel mevcutOtel = getHotelById(id);
        
        mevcutOtel.setName(guncelBilgiler.getName());
        mevcutOtel.setDescription(guncelBilgiler.getDescription());
        mevcutOtel.setStars(guncelBilgiler.getStars());
        mevcutOtel.setPhone(guncelBilgiler.getPhone());
        mevcutOtel.setImageUrl(guncelBilgiler.getImageUrl());

        // Not: Şehir güncellemek için Frontend'den { city: { id: 1 } } şeklinde gelmesi gerekir.
        // Şimdilik sadece temel bilgileri güncelliyoruz.
        
        return hotelRepository.save(mevcutOtel);
    }
    
 // ... Diğer metodların ...

    // --- YENİ EKLENEN: ARAMA SERVİSİ ---
    public Page<Hotel> searchHotels(String keyword, Pageable pageable) {
        return hotelRepository.findByNameContainingIgnoreCase(keyword, pageable);
    }
    
 // Gelişmiş Filtreleme Metodu
    public Page<Hotel> filterHotels(Long cityId, Integer stars, Pageable pageable) {
        if (cityId != null && stars != null) {
            return hotelRepository.findByCityIdAndStars(cityId, stars, pageable);
        } else if (cityId != null) {
            return hotelRepository.findByCityId(cityId, pageable);
        } else if (stars != null) {
            return hotelRepository.findByStars(stars, pageable);
        }
        return hotelRepository.findAll(pageable);
    }
    
 // HotelService.java içine...

    public String uploadImage(Long id, MultipartFile file) throws IOException {
        Hotel hotel = getHotelById(id);
        
        // Dosya ismini al
        String fileName = file.getOriginalFilename();
        
        // --- DÜZELTİLEN KISIM ---
        // "src" ile aynı hizadaki "uploads" klasörünü hedefliyoruz.
        Path uploadPath = Paths.get("uploads");
        
        // Klasör yoksa oluştur
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        try (InputStream inputStream = file.getInputStream()) {
            Path filePath = uploadPath.resolve(fileName);
            // Dosyayı kaydet
            Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
            
            // Veritabanına sadece dosya adını yaz (Örn: otel1.jpg)
            hotel.setImageUrl(fileName);
            hotelRepository.save(hotel);
            
            return "Resim yüklendi: " + fileName;
        } catch (IOException ioe) {
            throw new IOException("Dosya kaydedilemedi: " + fileName, ioe);
        }
    }
}