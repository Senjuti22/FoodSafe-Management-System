package com.foodsafe.repository;

import com.foodsafe.entity.Alert;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlertRepository extends JpaRepository<Alert, Long> {

    long countByResolvedFalse();
}
