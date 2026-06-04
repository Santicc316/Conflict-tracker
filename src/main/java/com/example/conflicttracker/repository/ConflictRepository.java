package com.example.conflicttracker.repository;

import com.example.conflicttracker.model.Conflict;
import com.example.conflicttracker.model.ConflictStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ConflictRepository extends JpaRepository<Conflict, Long> {

    List<Conflict> findByStatus(ConflictStatus status);

    @Query("SELECT DISTINCT c FROM Conflict c JOIN c.countries co WHERE co.code = :code")
    List<Conflict> findByCountryCode(@Param("code") String code);
}
