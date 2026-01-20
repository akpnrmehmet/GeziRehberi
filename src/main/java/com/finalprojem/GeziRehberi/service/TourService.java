package com.finalprojem.GeziRehberi.service;

import com.finalprojem.GeziRehberi.entity.Tour;
import com.finalprojem.GeziRehberi.repository.TourRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.util.StringUtils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.*;
import java.util.List;

@Service
public class TourService {
    private final TourRepository tourRepository;

    public TourService(TourRepository tourRepository) {
        this.tourRepository = tourRepository;
    }

    public List<Tour> getAllTours() { return tourRepository.findAll(); }
    public Tour saveTour(Tour tour) { return tourRepository.save(tour); }
    public void deleteTour(Long id) { tourRepository.deleteById(id); }
    public Tour getTourById(Long id) {
        return tourRepository.findById(id).orElseThrow(() -> new RuntimeException("Tur bulunamadı"));
    }

    // --- YENİ: RESİM YÜKLEME METODU ---
    public String uploadImage(Long id, MultipartFile file) throws IOException {
        Tour tour = getTourById(id);
        String fileName = StringUtils.cleanPath(file.getOriginalFilename());
        Path uploadPath = Paths.get("uploads");

        if (!Files.exists(uploadPath)) Files.createDirectories(uploadPath);

        try (InputStream inputStream = file.getInputStream()) {
            Path filePath = uploadPath.resolve(fileName);
            Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
            
            tour.setImageUrl(fileName);
            tourRepository.save(tour);
            return fileName;
        } catch (IOException ioe) {
            throw new IOException("Dosya kaydedilemedi: " + fileName, ioe);
        }
    }
}