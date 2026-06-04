package com.example.conflicttracker.service;

import com.example.conflicttracker.dto.CountryDTO;
import com.example.conflicttracker.exception.ResourceNotFoundException;
import com.example.conflicttracker.model.Country;
import com.example.conflicttracker.repository.CountryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class CountryService {

    private final CountryRepository countryRepository;
    private final DTOMapper mapper;

    public CountryService(CountryRepository countryRepository, DTOMapper mapper) {
        this.countryRepository = countryRepository;
        this.mapper = mapper;
    }

    public List<CountryDTO> findAll() {
        return countryRepository.findAll().stream()
                .map(mapper::toCountryDTO).collect(Collectors.toList());
    }

    public CountryDTO findByCode(String code) {
        Country c = countryRepository.findByCode(code.toUpperCase())
                .orElseThrow(() -> new ResourceNotFoundException("Country not found: " + code));
        return mapper.toCountryDTO(c);
    }
}
