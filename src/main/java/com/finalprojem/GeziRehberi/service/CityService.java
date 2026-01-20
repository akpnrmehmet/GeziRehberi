package com.finalprojem.GeziRehberi.service;

import com.finalprojem.GeziRehberi.dto.CityDto;
import com.finalprojem.GeziRehberi.entity.City;
import com.finalprojem.GeziRehberi.repository.CityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CityService {

    private final CityRepository cityRepository;

    public CityService(CityRepository cityRepository) {
        this.cityRepository = cityRepository;
    }

    // Şehir Ekleme
    public String createCity(CityDto cityDto) {
        City city = new City();
        city.setName(cityDto.getName());
        city.setPlateCode(cityDto.getPlateCode());
        
        cityRepository.save(city);
        return "Şehir başarıyla eklendi: " + city.getName();
    }
    
    // Tüm Şehirleri Listeleme (Test için lazım olacak)
    public List<City> getAllCities() {
        return cityRepository.findAll();
    }
}