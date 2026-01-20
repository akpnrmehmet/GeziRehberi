package com.finalprojem.GeziRehberi.repository;

import com.finalprojem.GeziRehberi.entity.Place;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlaceRepository extends JpaRepository<Place, Long> {
    
    // 1. Arama: İsminde (name) verilen kelime geçenleri bul (Büyük/küçük harf duyarsız)
    // Pageable sayesinde sayfalama yapacağız.
    Page<Place> findByNameContainingIgnoreCase(String name, Pageable pageable);

    // 2. Filtreleme: Belirli bir şehirdeki yerleri getir
    Page<Place> findByCityId(Long cityId, Pageable pageable);
}