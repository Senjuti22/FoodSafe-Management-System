package com.foodsafe.repository;

import com.foodsafe.entity.Batch;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface BatchRepository extends JpaRepository<Batch, Long> {

    List<Batch> findByExpiryDateBetween(LocalDate startDate, LocalDate endDate);

    List<Batch> findByExpiryDateBefore(LocalDate date);

    long countByExpiryDateBetween(LocalDate startDate, LocalDate endDate);

    long countByExpiryDateBefore(LocalDate date);
}
