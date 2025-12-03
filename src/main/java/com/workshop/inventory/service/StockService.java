package com.workshop.inventory.service;

import com.workshop.inventory.model.Stock;
import com.workshop.inventory.repository.StockRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StockService {

    private final StockRepository stockRepository;

    @Autowired
    public StockService(StockRepository stockRepository) {
        this.stockRepository = stockRepository;
    }

    public List<Stock> getAllStock() {
        return stockRepository.findAll();
    }

    public Optional<Stock> getStockById(Long id) {
        return stockRepository.findById(id);
    }

    public List<Stock> getStockByProduct(Long productId) {
        return stockRepository.findByProductId(productId);
    }

    public List<Stock> getStockByWarehouse(Long warehouseId) {
        return stockRepository.findByWarehouseId(warehouseId);
    }

    public Optional<Stock> getStockByProductAndWarehouse(Long productId, Long warehouseId) {
        return stockRepository.findByProductIdAndWarehouseId(productId, warehouseId);
    }

    public Stock createStock(Stock stock) {
        Optional<Stock> existingStock = stockRepository.findByProductIdAndWarehouseId(
                stock.getProduct().getId(),
                stock.getWarehouse().getId()
        );

        if (existingStock.isPresent()) {
            throw new IllegalArgumentException("Stock already exists for this product and warehouse combination");
        }

        return stockRepository.save(stock);
    }

    public Stock updateStock(Long id, Stock stockDetails) {
        Stock stock = stockRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Stock not found with id: " + id));

        stock.setQuantity(stockDetails.getQuantity());
        stock.setReorderLevel(stockDetails.getReorderLevel());

        return stockRepository.save(stock);
    }

    public void deleteStock(Long id) {
        if (!stockRepository.existsById(id)) {
            throw new IllegalArgumentException("Stock not found with id: " + id);
        }
        stockRepository.deleteById(id);
    }
}
