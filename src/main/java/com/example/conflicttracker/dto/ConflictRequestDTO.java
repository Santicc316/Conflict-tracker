package com.example.conflicttracker.dto;

import com.example.conflicttracker.model.ConflictStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class ConflictRequestDTO {

    @NotBlank(message = "Name is required")
    private String name;

    @NotNull(message = "Start date is required")
    private LocalDate startDate;

    @NotNull(message = "Status is required")
    private ConflictStatus status;

    private String description;

    private Set<Long> countryIds = new HashSet<>();

    public ConflictRequestDTO() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public ConflictStatus getStatus() { return status; }
    public void setStatus(ConflictStatus status) { this.status = status; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Set<Long> getCountryIds() { return countryIds; }
    public void setCountryIds(Set<Long> countryIds) { this.countryIds = countryIds; }
}
