package com.example.conflicttracker.dto;

import java.util.Set;

public class FactionResponseDTO {

    private Long id;
    private String name;
    private Long conflictId;
    private String conflictName;
    private Set<CountryDTO> supportingCountries;

    public FactionResponseDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Long getConflictId() { return conflictId; }
    public void setConflictId(Long conflictId) { this.conflictId = conflictId; }
    public String getConflictName() { return conflictName; }
    public void setConflictName(String conflictName) { this.conflictName = conflictName; }
    public Set<CountryDTO> getSupportingCountries() { return supportingCountries; }
    public void setSupportingCountries(Set<CountryDTO> supportingCountries) { this.supportingCountries = supportingCountries; }
}
