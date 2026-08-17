package com.foodsafe.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardSummary {

    private long totalProducts;
    private long totalSuppliers;
    private long totalInventoryRecords;
    private long batchesExpiringWithin7Days;
    private long expiredBatches;
    private long unresolvedAlerts;
    private Double averageFoodSafetyScore;
}
