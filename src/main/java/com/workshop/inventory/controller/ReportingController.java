package com.workshop.inventory.controller;

import com.workshop.inventory.dto.*;
import com.workshop.inventory.service.ReportingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class ReportingController {

    private final ReportingService reportingService;

    @Autowired
    public ReportingController(ReportingService reportingService) {
        this.reportingService = reportingService;
    }

    /**
     * GET /api/reports/inventory-value-by-category
     * Returns total inventory value grouped by category
     */
    @GetMapping("/inventory-value-by-category")
    public ResponseEntity<List<CategoryInventoryValueDTO>> getInventoryValueByCategory() {
        return ResponseEntity.ok(reportingService.getInventoryValueByCategory());
    }

    /**
     * GET /api/reports/low-stock-alerts
     * Returns products that are at or below their reorder level
     */
    @GetMapping("/low-stock-alerts")
    public ResponseEntity<List<LowStockAlertDTO>> getLowStockAlerts() {
        return ResponseEntity.ok(reportingService.getLowStockAlerts());
    }

    /**
     * GET /api/reports/warehouse-utilization
     * Returns warehouse capacity utilization metrics
     */
    @GetMapping("/warehouse-utilization")
    public ResponseEntity<List<WarehouseUtilizationDTO>> getWarehouseUtilization() {
        return ResponseEntity.ok(reportingService.getWarehouseUtilization());
    }

    /**
     * GET /api/reports/top-products?limit=N
     * Returns top N products by total quantity across all warehouses
     * Default limit is 10
     */
    @GetMapping("/top-products")
    public ResponseEntity<List<TopProductDTO>> getTopProducts(
            @RequestParam(required = false, defaultValue = "10") Integer limit) {
        return ResponseEntity.ok(reportingService.getTopProducts(limit));
    }
}
