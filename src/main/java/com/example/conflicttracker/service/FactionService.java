package com.example.conflicttracker.service;

import com.example.conflicttracker.dto.FactionRequestDTO;
import com.example.conflicttracker.dto.FactionResponseDTO;
import com.example.conflicttracker.exception.ResourceNotFoundException;
import com.example.conflicttracker.model.Conflict;
import com.example.conflicttracker.model.Country;
import com.example.conflicttracker.model.Faction;
import com.example.conflicttracker.repository.ConflictRepository;
import com.example.conflicttracker.repository.CountryRepository;
import com.example.conflicttracker.repository.FactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class FactionService {

    private final FactionRepository factionRepository;
    private final ConflictRepository conflictRepository;
    private final CountryRepository countryRepository;
    private final DTOMapper mapper;

    public FactionService(FactionRepository factionRepository,
                          ConflictRepository conflictRepository,
                          CountryRepository countryRepository,
                          DTOMapper mapper) {
        this.factionRepository = factionRepository;
        this.conflictRepository = conflictRepository;
        this.countryRepository = countryRepository;
        this.mapper = mapper;
    }

    public List<FactionResponseDTO> findAll() {
        return factionRepository.findAll().stream()
                .map(mapper::toFactionResponseDTO).collect(Collectors.toList());
    }

    public FactionResponseDTO findById(Long id) {
        return mapper.toFactionResponseDTO(getEntityOrThrow(id));
    }

    @Transactional
    public FactionResponseDTO create(FactionRequestDTO dto) {
        Faction f = new Faction();
        applyDTO(f, dto);
        return mapper.toFactionResponseDTO(factionRepository.save(f));
    }

    @Transactional
    public FactionResponseDTO update(Long id, FactionRequestDTO dto) {
        Faction f = getEntityOrThrow(id);
        applyDTO(f, dto);
        return mapper.toFactionResponseDTO(factionRepository.save(f));
    }

    @Transactional
    public void delete(Long id) {
        if (!factionRepository.existsById(id)) {
            throw new ResourceNotFoundException("Faction not found: " + id);
        }
        factionRepository.deleteById(id);
    }

    private void applyDTO(Faction f, FactionRequestDTO dto) {
        f.setName(dto.getName());
        Conflict c = conflictRepository.findById(dto.getConflictId())
                .orElseThrow(() -> new ResourceNotFoundException("Conflict not found: " + dto.getConflictId()));
        f.setConflict(c);

        if (dto.getSupportingCountryIds() != null) {
            Set<Country> supporters = new HashSet<>(countryRepository.findAllById(dto.getSupportingCountryIds()));
            f.setSupportingCountries(supporters);
        }
    }

    private Faction getEntityOrThrow(Long id) {
        return factionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Faction not found: " + id));
    }
}
