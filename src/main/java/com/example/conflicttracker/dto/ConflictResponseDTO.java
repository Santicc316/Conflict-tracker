package com.example.conflicttracker.dto;

import com.example.conflicttracker.model.ConflictStatus;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public class ConflictResponseDTO {

    private Long id;
    private String name;
    private LocalDate startDate;
    private ConflictStatus status;
    private String description;
    private Set<CountryDTO> countries;
    private List<FactionResponseDTO> factions;
    private int totalEvents;

    public ConflictResponseDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public ConflictStatus getStatus() { return status; }
    public void setStatus(ConflictStatus status) { this.status = status; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Set<CountryDTO> getCountries() { return countries; }
    public void setCountries(Set<CountryDTO> countries) { this.countries = countries; }
    public List<FactionResponseDTO> getFactions() { return factions; }
    public void setFactions(List<FactionResponseDTO> factions) { this.factions = factions; }
    public int getTotalEvents() { return totalEvents; }
    public void setTotalEvents(int totalEvents) { this.totalEvents = totalEvents; }
}
