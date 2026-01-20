package com.finalprojem.GeziRehberi.repository;

import com.finalprojem.GeziRehberi.entity.City;
import org.springframework.data.jpa.repository.JpaRepository; // BU IMPORT ÇOK ÖNEMLİ
import org.springframework.stereotype.Repository;

@Repository
public interface CityRepository extends JpaRepository<City, Long> {
    // JpaRepository sayesinde save, findById, findAll gibi metotlar otomatik gelir.
    // Ekstra bir şey yazmana gerek yok.
}