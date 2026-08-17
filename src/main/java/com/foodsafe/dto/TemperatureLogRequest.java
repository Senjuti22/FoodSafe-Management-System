package com.foodsafe.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TemperatureLogRequest {

    @NotNull(message = "Recorded temperature is required")
    private Double recordedTemperature;

    @NotNull(message = "Batch id is required")
    private Long batchId;
}
