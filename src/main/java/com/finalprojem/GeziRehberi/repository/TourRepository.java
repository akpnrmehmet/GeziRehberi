package com.finalprojem.GeziRehberi.repository;

import com.finalprojem.GeziRehberi.entity.Tour;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TourRepository extends JpaRepository<Tour, Long> {
    // Fiyata veya isme göre filtreleme eklenebilir
}