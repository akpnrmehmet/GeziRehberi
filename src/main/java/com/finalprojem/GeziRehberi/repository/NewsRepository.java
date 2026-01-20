package com.finalprojem.GeziRehberi.repository;

import com.finalprojem.GeziRehberi.entity.News;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NewsRepository extends JpaRepository<News, Long> {
    // Gerekirse başlığa göre arama eklenebilir
}