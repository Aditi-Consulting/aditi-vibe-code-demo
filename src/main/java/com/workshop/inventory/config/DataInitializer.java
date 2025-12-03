package com.workshop.inventory.config;

import com.workshop.inventory.model.Category;
import com.workshop.inventory.model.Product;
import com.workshop.inventory.model.Stock;
import com.workshop.inventory.model.Warehouse;
import com.workshop.inventory.repository.CategoryRepository;
import com.workshop.inventory.repository.ProductRepository;
import com.workshop.inventory.repository.StockRepository;
import com.workshop.inventory.repository.WarehouseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final WarehouseRepository warehouseRepository;
    private final ProductRepository productRepository;
    private final StockRepository stockRepository;

    @Autowired
    public DataInitializer(CategoryRepository categoryRepository,
                          WarehouseRepository warehouseRepository,
                          ProductRepository productRepository,
                          StockRepository stockRepository) {
        this.categoryRepository = categoryRepository;
        this.warehouseRepository = warehouseRepository;
        this.productRepository = productRepository;
        this.stockRepository = stockRepository;
    }

    @Override
    public void run(String... args) {
        if (categoryRepository.count() > 0) {
            return; // Data already initialized
        }

        // Create Categories
        Category electronics = new Category("Electronics", "Electronic devices and accessories");
        Category furniture = new Category("Furniture", "Office and home furniture");
        Category supplies = new Category("Office Supplies", "Stationary and office essentials");
        Category clothing = new Category("Clothing", "Apparel and accessories");

        categoryRepository.save(electronics);
        categoryRepository.save(furniture);
        categoryRepository.save(supplies);
        categoryRepository.save(clothing);

        // Create Warehouses
        Warehouse eastWarehouse = new Warehouse("East Coast Warehouse", "New York, NY", 10000);
        Warehouse westWarehouse = new Warehouse("West Coast Warehouse", "Los Angeles, CA", 8000);
        Warehouse centralWarehouse = new Warehouse("Central Warehouse", "Chicago, IL", 12000);

        warehouseRepository.save(eastWarehouse);
        warehouseRepository.save(westWarehouse);
        warehouseRepository.save(centralWarehouse);

        // Create Products
        Product laptop = new Product("ELEC-001", "Business Laptop", "High-performance laptop for business use",
                                     new BigDecimal("1299.99"), electronics);
        Product monitor = new Product("ELEC-002", "27-inch Monitor", "4K UHD display monitor",
                                      new BigDecimal("399.99"), electronics);
        Product keyboard = new Product("ELEC-003", "Mechanical Keyboard", "RGB backlit mechanical keyboard",
                                       new BigDecimal("129.99"), electronics);
        Product mouse = new Product("ELEC-004", "Wireless Mouse", "Ergonomic wireless mouse",
                                    new BigDecimal("49.99"), electronics);

        Product desk = new Product("FURN-001", "Standing Desk", "Adjustable height standing desk",
                                   new BigDecimal("599.99"), furniture);
        Product chair = new Product("FURN-002", "Office Chair", "Ergonomic office chair with lumbar support",
                                    new BigDecimal("349.99"), furniture);
        Product cabinet = new Product("FURN-003", "File Cabinet", "4-drawer filing cabinet",
                                      new BigDecimal("199.99"), furniture);

        Product paper = new Product("SUPP-001", "Printer Paper", "500 sheets white printer paper",
                                    new BigDecimal("9.99"), supplies);
        Product pens = new Product("SUPP-002", "Ballpoint Pens", "Pack of 12 blue ballpoint pens",
                                   new BigDecimal("5.99"), supplies);
        Product notebooks = new Product("SUPP-003", "Spiral Notebooks", "College ruled spiral notebooks, 3-pack",
                                        new BigDecimal("12.99"), supplies);

        Product tshirt = new Product("CLOT-001", "Company T-Shirt", "Branded company t-shirt",
                                     new BigDecimal("19.99"), clothing);
        Product hoodie = new Product("CLOT-002", "Company Hoodie", "Branded company hoodie",
                                     new BigDecimal("49.99"), clothing);

        productRepository.save(laptop);
        productRepository.save(monitor);
        productRepository.save(keyboard);
        productRepository.save(mouse);
        productRepository.save(desk);
        productRepository.save(chair);
        productRepository.save(cabinet);
        productRepository.save(paper);
        productRepository.save(pens);
        productRepository.save(notebooks);
        productRepository.save(tshirt);
        productRepository.save(hoodie);

        // Create Stock entries
        // East Coast Warehouse
        stockRepository.save(new Stock(laptop, eastWarehouse, 45, 10));
        stockRepository.save(new Stock(monitor, eastWarehouse, 78, 15));
        stockRepository.save(new Stock(keyboard, eastWarehouse, 120, 25));
        stockRepository.save(new Stock(mouse, eastWarehouse, 200, 30));
        stockRepository.save(new Stock(desk, eastWarehouse, 25, 5));
        stockRepository.save(new Stock(chair, eastWarehouse, 60, 10));
        stockRepository.save(new Stock(paper, eastWarehouse, 500, 100));
        stockRepository.save(new Stock(pens, eastWarehouse, 300, 50));
        stockRepository.save(new Stock(tshirt, eastWarehouse, 150, 30));

        // West Coast Warehouse
        stockRepository.save(new Stock(laptop, westWarehouse, 38, 10));
        stockRepository.save(new Stock(monitor, westWarehouse, 65, 15));
        stockRepository.save(new Stock(keyboard, westWarehouse, 95, 25));
        stockRepository.save(new Stock(mouse, westWarehouse, 180, 30));
        stockRepository.save(new Stock(desk, westWarehouse, 30, 5));
        stockRepository.save(new Stock(chair, westWarehouse, 55, 10));
        stockRepository.save(new Stock(cabinet, westWarehouse, 40, 8));
        stockRepository.save(new Stock(notebooks, westWarehouse, 250, 50));
        stockRepository.save(new Stock(hoodie, westWarehouse, 100, 20));

        // Central Warehouse
        stockRepository.save(new Stock(laptop, centralWarehouse, 52, 10));
        stockRepository.save(new Stock(monitor, centralWarehouse, 88, 15));
        stockRepository.save(new Stock(keyboard, centralWarehouse, 110, 25));
        stockRepository.save(new Stock(desk, centralWarehouse, 35, 5));
        stockRepository.save(new Stock(chair, centralWarehouse, 70, 10));
        stockRepository.save(new Stock(cabinet, centralWarehouse, 50, 8));
        stockRepository.save(new Stock(paper, centralWarehouse, 600, 100));
        stockRepository.save(new Stock(pens, centralWarehouse, 400, 50));
        stockRepository.save(new Stock(notebooks, centralWarehouse, 300, 50));
        stockRepository.save(new Stock(tshirt, centralWarehouse, 200, 30));
        stockRepository.save(new Stock(hoodie, centralWarehouse, 120, 20));

        System.out.println("Sample data initialized successfully!");
    }
}
