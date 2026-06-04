package com.example.conflicttracker.repository;

import com.example.conflicttracker.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByConflictIdOrderByEventDateDesc(Long conflictId);
}
