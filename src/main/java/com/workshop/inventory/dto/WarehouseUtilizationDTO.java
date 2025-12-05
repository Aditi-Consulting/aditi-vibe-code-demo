package com.workshop.inventory.dto;

public class WarehouseUtilizationDTO {
    private String warehouseName;
    private String location;
    private Long totalItems;
    private Integer capacity;
    private Double utilizationPercentage;
    private Long uniqueProducts;
    private Double totalInventoryValue;

    public WarehouseUtilizationDTO() {
    }

    public WarehouseUtilizationDTO(String warehouseName, String location, Long totalItems,
                                  Integer capacity, Double utilizationPercentage,
                                  Long uniqueProducts, Double totalInventoryValue) {
        this.warehouseName = warehouseName;
        this.location = location;
        this.totalItems = totalItems;
        this.capacity = capacity;
        this.utilizationPercentage = utilizationPercentage;
        this.uniqueProducts = uniqueProducts;
        this.totalInventoryValue = totalInventoryValue;
    }

    public String getWarehouseName() {
        return warehouseName;
    }

    public void setWarehouseName(String warehouseName) {
        this.warehouseName = warehouseName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Long getTotalItems() {
        return totalItems;
    }

    public void setTotalItems(Long totalItems) {
        this.totalItems = totalItems;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public Double getUtilizationPercentage() {
        return utilizationPercentage;
    }

    public void setUtilizationPercentage(Double utilizationPercentage) {
        this.utilizationPercentage = utilizationPercentage;
    }

    public Long getUniqueProducts() {
        return uniqueProducts;
    }

    public void setUniqueProducts(Long uniqueProducts) {
        this.uniqueProducts = uniqueProducts;
    }

    public Double getTotalInventoryValue() {
        return totalInventoryValue;
    }

    public void setTotalInventoryValue(Double totalInventoryValue) {
        this.totalInventoryValue = totalInventoryValue;
    }
}
