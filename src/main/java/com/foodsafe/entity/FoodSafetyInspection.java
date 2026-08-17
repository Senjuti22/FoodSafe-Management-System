package com.foodsafe.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "food_safety_inspections")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FoodSafetyInspection {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Inspection date is required")
    private LocalDate inspectionDate;

    @NotBlank(message = "Inspector name is required")
    private String inspectorName;

    @PositiveOrZero(message = "Hygiene score cannot be negative")
    private Double hygieneScore;

    @PositiveOrZero(message = "Packaging score cannot be negative")
    private Double packagingScore;

    @PositiveOrZero(message = "Temperature score cannot be negative")
    private Double temperatureScore;

    // Calculated automatically by the service from the three sub-scores.
    private Double overallScore;

    @Column(length = 1000)
    private String remarks;
}
