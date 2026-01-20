package com.finalprojem.GeziRehberi.repository;

import com.finalprojem.GeziRehberi.entity.Hotel;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
    // Şehir ID'sine göre otelleri getir
	Page<Hotel> findByCityId(Long cityId, Pageable pageable);
    Page<Hotel> findByNameContainingIgnoreCase(String name, Pageable pageable);
    Page<Hotel> findByStars(Integer stars, Pageable pageable);
    Page<Hotel> findByCityIdAndStars(Long cityId, Integer stars, Pageable pageable);
}