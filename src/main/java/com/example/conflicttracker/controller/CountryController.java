package com.example.conflicttracker.controller;

import com.example.conflicttracker.dto.ConflictResponseDTO;
import com.example.conflicttracker.dto.CountryDTO;
import com.example.conflicttracker.service.ConflictService;
import com.example.conflicttracker.service.CountryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/countries")
public class CountryController {

    private final CountryService countryService;
    private final ConflictService conflictService;

    public CountryController(CountryService countryService, ConflictService conflictService) {
        this.countryService = countryService;
        this.conflictService = conflictService;
    }

    @GetMapping
    public List<CountryDTO> getAll() {
        return countryService.findAll();
    }

    @GetMapping("/{code}")
    public CountryDTO getByCode(@PathVariable String code) {
        return countryService.findByCode(code);
    }

    @GetMapping("/{code}/conflicts")
    public List<ConflictResponseDTO> getConflictsByCountry(@PathVariable String code) {
        return conflictService.findByCountryCode(code.toUpperCase());
    }
}
