package com.finalprojem.GeziRehberi.controller;

import com.finalprojem.GeziRehberi.dto.CityDto;
import com.finalprojem.GeziRehberi.entity.City;
import com.finalprojem.GeziRehberi.service.CityService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cities")
public class CityController {

    private final CityService cityService;

    public CityController(CityService cityService) {
        this.cityService = cityService;
    }

    @PostMapping("/add")
    public String addCity(@RequestBody CityDto cityDto) {
        return cityService.createCity(cityDto);
    }
    
    @GetMapping
    public List<City> getAll() {
        return cityService.getAllCities();
    }
}