package com.example.conflicttracker.controller;

import com.example.conflicttracker.dto.FactionRequestDTO;
import com.example.conflicttracker.dto.FactionResponseDTO;
import com.example.conflicttracker.service.FactionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/factions")
public class FactionController {

    private final FactionService service;

    public FactionController(FactionService service) {
        this.service = service;
    }

    @GetMapping
    public List<FactionResponseDTO> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public FactionResponseDTO getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<FactionResponseDTO> create(@Valid @RequestBody FactionRequestDTO dto) {
        FactionResponseDTO created = service.create(dto);
        return ResponseEntity
                .created(URI.create("/api/v1/factions/" + created.getId()))
                .body(created);
    }

    @PutMapping("/{id}")
    public FactionResponseDTO update(@PathVariable Long id, @Valid @RequestBody FactionRequestDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
