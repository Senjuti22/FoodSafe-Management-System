package com.foodsafe.repository;

import com.foodsafe.entity.FoodSafetyInspection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface FoodSafetyInspectionRepository extends JpaRepository<FoodSafetyInspection, Long> {

    @Query("SELECT AVG(f.overallScore) FROM FoodSafetyInspection f")
    Double findAverageOverallScore();
}
