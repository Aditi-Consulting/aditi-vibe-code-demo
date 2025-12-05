package com.workshop.inventory.dto;

public class CategoryInventoryValueDTO {
    private String categoryName;
    private Long totalQuantity;
    private Double totalValue;

    public CategoryInventoryValueDTO() {
    }

    public CategoryInventoryValueDTO(String categoryName, Long totalQuantity, Double totalValue) {
        this.categoryName = categoryName;
        this.totalQuantity = totalQuantity;
        this.totalValue = totalValue;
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

    public Double getTotalValue() {
        return totalValue;
    }

    public void setTotalValue(Double totalValue) {
        this.totalValue = totalValue;
    }
}
