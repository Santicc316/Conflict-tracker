package com.example.conflicttracker.controller;

import com.example.conflicttracker.dto.ConflictRequestDTO;
import com.example.conflicttracker.dto.ConflictResponseDTO;
import com.example.conflicttracker.model.ConflictStatus;
import com.example.conflicttracker.service.ConflictService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/conflicts")
public class ConflictController {

    private final ConflictService service;

    public ConflictController(ConflictService service) {
        this.service = service;
    }

    @GetMapping
    public List<ConflictResponseDTO> getAll(@RequestParam(required = false) ConflictStatus status) {
        return service.findAll(status);
    }

    @GetMapping("/{id}")
    public ConflictResponseDTO getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<ConflictResponseDTO> create(@Valid @RequestBody ConflictRequestDTO dto) {
        ConflictResponseDTO created = service.create(dto);
        return ResponseEntity
                .created(URI.create("/api/v1/conflicts/" + created.getId()))
                .body(created);
    }

    @PutMapping("/{id}")
    public ConflictResponseDTO update(@PathVariable Long id, @Valid @RequestBody ConflictRequestDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
