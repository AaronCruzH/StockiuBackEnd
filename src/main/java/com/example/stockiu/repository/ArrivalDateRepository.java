package com.example.stockiu.repository;

import com.example.stockiu.model.ArrivalDate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface ArrivalDateRepository extends JpaRepository<ArrivalDate, Long> {
    @Query("SELECT a FROM ArrivalDate a WHERE a.date = ?1")
    Optional<ArrivalDate> findByDate(LocalDateTime dateTime);
}
