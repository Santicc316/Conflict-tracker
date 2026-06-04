package com.example.conflicttracker.service;

import com.example.conflicttracker.dto.ConflictRequestDTO;
import com.example.conflicttracker.dto.ConflictResponseDTO;
import com.example.conflicttracker.exception.ResourceNotFoundException;
import com.example.conflicttracker.model.Conflict;
import com.example.conflicttracker.model.ConflictStatus;
import com.example.conflicttracker.model.Country;
import com.example.conflicttracker.repository.ConflictRepository;
import com.example.conflicttracker.repository.CountryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class ConflictService {

    private final ConflictRepository conflictRepository;
    private final CountryRepository countryRepository;
    private final DTOMapper mapper;

    public ConflictService(ConflictRepository conflictRepository,
                           CountryRepository countryRepository,
                           DTOMapper mapper) {
        this.conflictRepository = conflictRepository;
        this.countryRepository = countryRepository;
        this.mapper = mapper;
    }

    public List<ConflictResponseDTO> findAll(ConflictStatus status) {
        List<Conflict> list = (status != null)
            ? conflictRepository.findByStatus(status)
            : conflictRepository.findAll();
        return list.stream().map(mapper::toConflictResponseDTO).collect(Collectors.toList());
    }

    public ConflictResponseDTO findById(Long id) {
        return mapper.toConflictResponseDTO(getEntityOrThrow(id));
    }

    public List<ConflictResponseDTO> findByCountryCode(String code) {
        return conflictRepository.findByCountryCode(code).stream()
                .map(mapper::toConflictResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public ConflictResponseDTO create(ConflictRequestDTO dto) {
        Conflict c = new Conflict();
        applyDTO(c, dto);
        Conflict saved = conflictRepository.save(c);
        return mapper.toConflictResponseDTO(saved);
    }

    @Transactional
    public ConflictResponseDTO update(Long id, ConflictRequestDTO dto) {
        Conflict c = getEntityOrThrow(id);
        applyDTO(c, dto);
        return mapper.toConflictResponseDTO(conflictRepository.save(c));
    }

    @Transactional
    public void delete(Long id) {
        if (!conflictRepository.existsById(id)) {
            throw new ResourceNotFoundException("Conflict not found: " + id);
        }
        conflictRepository.deleteById(id);
    }

    private void applyDTO(Conflict c, ConflictRequestDTO dto) {
        c.setName(dto.getName());
        c.setStartDate(dto.getStartDate());
        c.setStatus(dto.getStatus());
        c.setDescription(dto.getDescription());

        if (dto.getCountryIds() != null && !dto.getCountryIds().isEmpty()) {
            Set<Country> countries = new HashSet<>(countryRepository.findAllById(dto.getCountryIds()));
            c.setCountries(countries);
        }
    }

    public Conflict getEntityOrThrow(Long id) {
        return conflictRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Conflict not found: " + id));
    }
}
