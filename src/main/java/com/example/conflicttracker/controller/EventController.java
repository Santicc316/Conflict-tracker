package com.example.conflicttracker.controller;

import com.example.conflicttracker.dto.EventRequestDTO;
import com.example.conflicttracker.dto.EventResponseDTO;
import com.example.conflicttracker.service.EventService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/events")
public class EventController {

    private final EventService service;

    public EventController(EventService service) {
        this.service = service;
    }

    @GetMapping
    public List<EventResponseDTO> getAll(@RequestParam(required = false) Long conflictId) {
        if (conflictId != null) return service.findByConflict(conflictId);
        return service.findAll();
    }

    @GetMapping("/{id}")
    public EventResponseDTO getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<EventResponseDTO> create(@Valid @RequestBody EventRequestDTO dto) {
        EventResponseDTO created = service.create(dto);
        return ResponseEntity
                .created(URI.create("/api/v1/events/" + created.getId()))
                .body(created);
    }

    @PutMapping("/{id}")
    public EventResponseDTO update(@PathVariable Long id, @Valid @RequestBody EventRequestDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
