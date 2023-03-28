package com.example.stockiu.repository;

import com.example.stockiu.model.DelegationDate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.Optional;

public interface DelegationDateRepository extends JpaRepository<DelegationDate, Long> {
    @Query("SELECT a FROM DelegationDate a WHERE a.date = ?1")
    Optional<DelegationDate> findByDate(LocalDateTime dateTime);
}
