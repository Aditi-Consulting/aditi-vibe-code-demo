package com.workshop.inventory.dto;

public class TopProductDTO {
    private String productSku;
    private String productName;
    private String categoryName;
    private Long totalQuantity;
    private Long warehouseCount;
    private Double totalValue;
    private Double averageQuantityPerWarehouse;

    public TopProductDTO() {
    }

    public TopProductDTO(String productSku, String productName, String categoryName,
                        Long totalQuantity, Long warehouseCount, Double totalValue,
                        Double averageQuantityPerWarehouse) {
        this.productSku = productSku;
        this.productName = productName;
        this.categoryName = categoryName;
        this.totalQuantity = totalQuantity;
        this.warehouseCount = warehouseCount;
        this.totalValue = totalValue;
        this.averageQuantityPerWarehouse = averageQuantityPerWarehouse;
    }

    public String getProductSku() {
        return productSku;
    }

    public void setProductSku(String productSku) {
        this.productSku = productSku;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public Long getTotalQuantity() {
        return totalQuantity;
    }

    public void setTotalQuantity(Long totalQuantity) {
        this.totalQuantity = totalQuantity;
    }

    public Long getWarehouseCount() {
        return warehouseCount;
    }

    public void setWarehouseCount(Long warehouseCount) {
        this.warehouseCount = warehouseCount;
    }

    public Double getTotalValue() {
        return totalValue;
    }

    public void setTotalValue(Double totalValue) {
        this.totalValue = totalValue;
    }

    public Double getAverageQuantityPerWarehouse() {
        return averageQuantityPerWarehouse;
    }

    public void setAverageQuantityPerWarehouse(Double averageQuantityPerWarehouse) {
        this.averageQuantityPerWarehouse = averageQuantityPerWarehouse;
    }
}
