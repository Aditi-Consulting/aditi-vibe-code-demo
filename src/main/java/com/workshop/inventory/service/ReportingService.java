package com.workshop.inventory.service;

import com.workshop.inventory.dto.*;
import com.workshop.inventory.model.Stock;
import com.workshop.inventory.model.Warehouse;
import com.workshop.inventory.repository.StockRepository;
import com.workshop.inventory.repository.WarehouseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ReportingService {

    private final StockRepository stockRepository;
    private final WarehouseRepository warehouseRepository;

    @Autowired
    public ReportingService(StockRepository stockRepository, WarehouseRepository warehouseRepository) {
        this.stockRepository = stockRepository;
        this.warehouseRepository = warehouseRepository;
    }

    /**
     * Calculate total inventory value grouped by category
     */
    public List<CategoryInventoryValueDTO> getInventoryValueByCategory() {
        List<Stock> allStock = stockRepository.findAll();

        // Group by category and calculate totals
        Map<String, CategoryInventoryValueDTO> categoryMap = new HashMap<>();

        for (Stock stock : allStock) {
            String categoryName = stock.getProduct().getCategory().getName();

            CategoryInventoryValueDTO dto = categoryMap.getOrDefault(categoryName,
                new CategoryInventoryValueDTO(categoryName, 0L, 0.0));

            // Add quantity and value
            dto.setTotalQuantity(dto.getTotalQuantity() + stock.getQuantity());
            BigDecimal itemValue = stock.getProduct().getUnitPrice()
                .multiply(BigDecimal.valueOf(stock.getQuantity()));
            dto.setTotalValue(dto.getTotalValue() + itemValue.doubleValue());

            categoryMap.put(categoryName, dto);
        }

        // Sort by total value descending
        return categoryMap.values().stream()
            .sorted((a, b) -> Double.compare(b.getTotalValue(), a.getTotalValue()))
            .collect(Collectors.toList());
    }

    /**
     * Get products that are at or below their reorder level
     */
    public List<LowStockAlertDTO> getLowStockAlerts() {
        List<Stock> allStock = stockRepository.findAll();

        return allStock.stream()
            .filter(stock -> stock.getReorderLevel() != null &&
                           stock.getQuantity() <= stock.getReorderLevel())
            .map(stock -> {
                int recommendedOrder = (stock.getReorderLevel() * 2) - stock.getQuantity();
                return new LowStockAlertDTO(
                    stock.getProduct().getSku(),
                    stock.getProduct().getName(),
                    stock.getWarehouse().getName(),
                    stock.getQuantity(),
                    stock.getReorderLevel(),
                    Math.max(recommendedOrder, 0)
                );
            })
            .sorted(Comparator.comparing(LowStockAlertDTO::getWarehouseName)
                             .thenComparing(LowStockAlertDTO::getProductName))
            .collect(Collectors.toList());
    }

    /**
     * Calculate warehouse capacity utilization metrics
     */
    public List<WarehouseUtilizationDTO> getWarehouseUtilization() {
        List<Warehouse> warehouses = warehouseRepository.findAll();
        List<WarehouseUtilizationDTO> result = new ArrayList<>();

        for (Warehouse warehouse : warehouses) {
            List<Stock> warehouseStock = stockRepository.findByWarehouseId(warehouse.getId());

            long totalItems = warehouseStock.stream()
                .mapToLong(Stock::getQuantity)
                .sum();

            double utilizationPercentage = warehouse.getCapacity() > 0
                ? (totalItems * 100.0) / warehouse.getCapacity()
                : 0.0;

            long uniqueProducts = warehouseStock.size();

            double totalValue = warehouseStock.stream()
                .mapToDouble(stock -> stock.getProduct().getUnitPrice()
                    .multiply(BigDecimal.valueOf(stock.getQuantity()))
                    .doubleValue())
                .sum();

            result.add(new WarehouseUtilizationDTO(
                warehouse.getName(),
                warehouse.getLocation(),
                totalItems,
                warehouse.getCapacity(),
                Math.round(utilizationPercentage * 100.0) / 100.0,
                uniqueProducts,
                Math.round(totalValue * 100.0) / 100.0
            ));
        }

        // Sort by utilization percentage descending
        return result.stream()
            .sorted((a, b) -> Double.compare(b.getUtilizationPercentage(), a.getUtilizationPercentage()))
            .collect(Collectors.toList());
    }

    /**
     * Get top products by total quantity across all warehouses
     */
    public List<TopProductDTO> getTopProducts(Integer limit) {
        List<Stock> allStock = stockRepository.findAll();

        // Group by product
        Map<Long, List<Stock>> productStockMap = allStock.stream()
            .collect(Collectors.groupingBy(stock -> stock.getProduct().getId()));

        List<TopProductDTO> result = new ArrayList<>();

        for (Map.Entry<Long, List<Stock>> entry : productStockMap.entrySet()) {
            List<Stock> productStocks = entry.getValue();
            Stock firstStock = productStocks.get(0);

            long totalQuantity = productStocks.stream()
                .mapToLong(Stock::getQuantity)
                .sum();

            long warehouseCount = productStocks.size();

            double totalValue = firstStock.getProduct().getUnitPrice()
                .multiply(BigDecimal.valueOf(totalQuantity))
                .doubleValue();

            double avgQuantity = warehouseCount > 0
                ? (double) totalQuantity / warehouseCount
                : 0.0;

            result.add(new TopProductDTO(
                firstStock.getProduct().getSku(),
                firstStock.getProduct().getName(),
                firstStock.getProduct().getCategory().getName(),
                totalQuantity,
                warehouseCount,
                Math.round(totalValue * 100.0) / 100.0,
                Math.round(avgQuantity * 100.0) / 100.0
            ));
        }

        // Sort by total quantity descending and limit
        return result.stream()
            .sorted((a, b) -> Long.compare(b.getTotalQuantity(), a.getTotalQuantity()))
            .limit(limit != null && limit > 0 ? limit : 10)
            .collect(Collectors.toList());
    }
}
