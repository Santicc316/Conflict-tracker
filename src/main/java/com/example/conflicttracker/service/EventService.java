package com.example.conflicttracker.service;

import com.example.conflicttracker.dto.EventRequestDTO;
import com.example.conflicttracker.dto.EventResponseDTO;
import com.example.conflicttracker.exception.ResourceNotFoundException;
import com.example.conflicttracker.model.Conflict;
import com.example.conflicttracker.model.Event;
import com.example.conflicttracker.repository.ConflictRepository;
import com.example.conflicttracker.repository.EventRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class EventService {

    private final EventRepository eventRepository;
    private final ConflictRepository conflictRepository;
    private final DTOMapper mapper;

    public EventService(EventRepository eventRepository,
                        ConflictRepository conflictRepository,
                        DTOMapper mapper) {
        this.eventRepository = eventRepository;
        this.conflictRepository = conflictRepository;
        this.mapper = mapper;
    }

    public List<EventResponseDTO> findAll() {
        return eventRepository.findAll().stream()
                .map(mapper::toEventResponseDTO).collect(Collectors.toList());
    }

    public EventResponseDTO findById(Long id) {
        return mapper.toEventResponseDTO(getEntityOrThrow(id));
    }

    public List<EventResponseDTO> findByConflict(Long conflictId) {
        return eventRepository.findByConflictIdOrderByEventDateDesc(conflictId).stream()
                .map(mapper::toEventResponseDTO).collect(Collectors.toList());
    }

    @Transactional
    public EventResponseDTO create(EventRequestDTO dto) {
        Event e = new Event();
        applyDTO(e, dto);
        return mapper.toEventResponseDTO(eventRepository.save(e));
    }

    @Transactional
    public EventResponseDTO update(Long id, EventRequestDTO dto) {
        Event e = getEntityOrThrow(id);
        applyDTO(e, dto);
        return mapper.toEventResponseDTO(eventRepository.save(e));
    }

    @Transactional
    public void delete(Long id) {
        if (!eventRepository.existsById(id)) {
            throw new ResourceNotFoundException("Event not found: " + id);
        }
        eventRepository.deleteById(id);
    }

    private void applyDTO(Event e, EventRequestDTO dto) {
        e.setEventDate(dto.getEventDate());
        e.setLocation(dto.getLocation());
        e.setDescription(dto.getDescription());
        Conflict c = conflictRepository.findById(dto.getConflictId())
                .orElseThrow(() -> new ResourceNotFoundException("Conflict not found: " + dto.getConflictId()));
        e.setConflict(c);
    }

    private Event getEntityOrThrow(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found: " + id));
    }
}
