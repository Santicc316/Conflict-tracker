package com.example.conflicttracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.HashSet;
import java.util.Set;

public class FactionRequestDTO {

    @NotBlank(message = "Name is required")
    private String name;

    @NotNull(message = "Conflict ID is required")
    private Long conflictId;

    private Set<Long> supportingCountryIds = new HashSet<>();

    public FactionRequestDTO() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Long getConflictId() { return conflictId; }
    public void setConflictId(Long conflictId) { this.conflictId = conflictId; }
    public Set<Long> getSupportingCountryIds() { return supportingCountryIds; }
    public void setSupportingCountryIds(Set<Long> ids) { this.supportingCountryIds = ids; }
}
