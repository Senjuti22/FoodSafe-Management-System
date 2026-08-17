package com.foodsafe.controller;

import com.foodsafe.dto.TemperatureLogRequest;
import com.foodsafe.entity.FoodSafetyInspection;
import com.foodsafe.entity.TemperatureLog;
import com.foodsafe.service.InspectionService;
import com.foodsafe.service.TemperatureLogService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class FoodSafetyController {

    private final InspectionService inspectionService;
    private final TemperatureLogService temperatureLogService;

    public FoodSafetyController(InspectionService inspectionService,
                               TemperatureLogService temperatureLogService) {
        this.inspectionService = inspectionService;
        this.temperatureLogService = temperatureLogService;
    }

    @GetMapping("/inspections")
    public ResponseEntity<List<FoodSafetyInspection>> getAllInspections() {
        return ResponseEntity.ok(inspectionService.getAllInspections());
    }

    @PostMapping("/inspections")
    public ResponseEntity<FoodSafetyInspection> createInspection(
            @Valid @RequestBody FoodSafetyInspection inspection) {
        return new ResponseEntity<>(inspectionService.createInspection(inspection), HttpStatus.CREATED);
    }

    @GetMapping("/temperature-logs")
    public ResponseEntity<List<TemperatureLog>> getAllTemperatureLogs() {
        return ResponseEntity.ok(temperatureLogService.getAllTemperatureLogs());
    }

    @PostMapping("/temperature-logs")
    public ResponseEntity<TemperatureLog> createTemperatureLog(
            @Valid @RequestBody TemperatureLogRequest request) {
        return new ResponseEntity<>(temperatureLogService.createTemperatureLog(request), HttpStatus.CREATED);
    }
}
