package com.example.conflicttracker.service;

import com.example.conflicttracker.dto.*;
import com.example.conflicttracker.model.*;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class DTOMapper {

    public CountryDTO toCountryDTO(Country country) {
        return new CountryDTO(country.getId(), country.getName(), country.getCode());
    }

    public ConflictResponseDTO toConflictResponseDTO(Conflict c) {
        ConflictResponseDTO dto = new ConflictResponseDTO();
        dto.setId(c.getId());
        dto.setName(c.getName());
        dto.setStartDate(c.getStartDate());
        dto.setStatus(c.getStatus());
        dto.setDescription(c.getDescription());
        dto.setCountries(c.getCountries().stream().map(this::toCountryDTO).collect(Collectors.toSet()));
        dto.setFactions(c.getFactions().stream().map(this::toFactionResponseDTO).collect(Collectors.toList()));
        dto.setTotalEvents(c.getEvents().size());
        return dto;
    }

    public FactionResponseDTO toFactionResponseDTO(Faction f) {
        FactionResponseDTO dto = new FactionResponseDTO();
        dto.setId(f.getId());
        dto.setName(f.getName());
        dto.setConflictId(f.getConflict().getId());
        dto.setConflictName(f.getConflict().getName());
        dto.setSupportingCountries(f.getSupportingCountries().stream().map(this::toCountryDTO).collect(Collectors.toSet()));
        return dto;
    }

    public EventResponseDTO toEventResponseDTO(Event e) {
        EventResponseDTO dto = new EventResponseDTO();
        dto.setId(e.getId());
        dto.setEventDate(e.getEventDate());
        dto.setLocation(e.getLocation());
        dto.setDescription(e.getDescription());
        dto.setConflictId(e.getConflict().getId());
        dto.setConflictName(e.getConflict().getName());
        return dto;
    }
}
