# API Reference

Base URL: `http://localhost:8080`

All endpoints accept and return JSON.

## Categories

### Get All Categories
```
GET /api/categories
```

**Response:**
```json
[
  {
    "id": 1,
    "name": "Electronics",
    "description": "Electronic devices and accessories"
  }
]
```

### Get Category by ID
```
GET /api/categories/{id}
```

### Create Category
```
POST /api/categories
Content-Type: application/json

{
  "name": "New Category",
  "description": "Category description"
}
```

### Update Category
```
PUT /api/categories/{id}
Content-Type: application/json

{
  "name": "Updated Name",
  "description": "Updated description"
}
```

### Delete Category
```
DELETE /api/categories/{id}
```

## Warehouses

### Get All Warehouses
```
GET /api/warehouses
```

**Response:**
```json
[
  {
    "id": 1,
    "name": "East Coast Warehouse",
    "location": "New York, NY",
    "capacity": 10000
  }
]
```

### Get Warehouse by ID
```
GET /api/warehouses/{id}
```

### Create Warehouse
```
POST /api/warehouses
Content-Type: application/json

{
  "name": "New Warehouse",
  "location": "City, State",
  "capacity": 5000
}
```

### Update Warehouse
```
PUT /api/warehouses/{id}
Content-Type: application/json

{
  "name": "Updated Name",
  "location": "Updated Location",
  "capacity": 7500
}
```

### Delete Warehouse
```
DELETE /api/warehouses/{id}
```

## Products

### Get All Products
```
GET /api/products
```

**Response:**
```json
[
  {
    "id": 1,
    "sku": "ELEC-001",
    "name": "Business Laptop",
    "description": "High-performance laptop for business use",
    "unitPrice": 1299.99,
    "category": {
      "id": 1,
      "name": "Electronics",
      "description": "Electronic devices and accessories"
    }
  }
]
```

### Get Product by ID
```
GET /api/products/{id}
```

### Get Product by SKU
```
GET /api/products/sku/{sku}
```

**Example:**
```
GET /api/products/sku/ELEC-001
```

### Get Products by Category
```
GET /api/products/category/{categoryId}
```

### Create Product
```
POST /api/products
Content-Type: application/json

{
  "sku": "ELEC-005",
  "name": "Webcam",
  "description": "HD webcam",
  "unitPrice": 89.99,
  "category": {
    "id": 1
  }
}
```

### Update Product
```
PUT /api/products/{id}
Content-Type: application/json

{
  "sku": "ELEC-005",
  "name": "Updated Product Name",
  "description": "Updated description",
  "unitPrice": 99.99,
  "category": {
    "id": 1
  }
}
```

### Delete Product
```
DELETE /api/products/{id}
```

## Stock

### Get All Stock
```
GET /api/stock
```

**Response:**
```json
[
  {
    "id": 1,
    "product": {
      "id": 1,
      "sku": "ELEC-001",
      "name": "Business Laptop",
      "description": "High-performance laptop for business use",
      "unitPrice": 1299.99,
      "category": {
        "id": 1,
        "name": "Electronics",
        "description": "Electronic devices and accessories"
      }
    },
    "warehouse": {
      "id": 1,
      "name": "East Coast Warehouse",
      "location": "New York, NY",
      "capacity": 10000
    },
    "quantity": 45,
    "reorderLevel": 10
  }
]
```

### Get Stock by ID
```
GET /api/stock/{id}
```

### Get Stock by Product
```
GET /api/stock/product/{productId}
```

Returns all stock entries for a specific product across all warehouses.

### Get Stock by Warehouse
```
GET /api/stock/warehouse/{warehouseId}
```

Returns all stock entries in a specific warehouse.

### Create Stock Entry
```
POST /api/stock
Content-Type: application/json

{
  "product": {
    "id": 1
  },
  "warehouse": {
    "id": 1
  },
  "quantity": 100,
  "reorderLevel": 20
}
```

**Note:** Each product can only have one stock entry per warehouse. Attempting to create a duplicate will result in an error.

### Update Stock
```
PUT /api/stock/{id}
Content-Type: application/json

{
  "quantity": 150,
  "reorderLevel": 25
}
```

**Note:** You can only update quantity and reorderLevel. Product and warehouse cannot be changed.

### Delete Stock Entry
```
DELETE /api/stock/{id}
```

## HTTP Status Codes

- `200 OK` - Successful GET or PUT request
- `201 Created` - Successful POST request
- `204 No Content` - Successful DELETE request
- `400 Bad Request` - Invalid request data or validation error
- `404 Not Found` - Resource not found

## Sample Queries

### Get total inventory for a product
```bash
curl http://localhost:8080/api/stock/product/1
```

### Get all electronics
```bash
curl http://localhost:8080/api/products/category/1
```

### Get East Coast warehouse inventory
```bash
curl http://localhost:8080/api/stock/warehouse/1
```

## Notes for Workshop Participants

This API provides the foundation for building reporting and analytics features. Consider:

1. **Aggregate Queries**: Calculate total inventory value, stock levels by category, etc.
2. **Business Logic**: Identify low-stock items, calculate warehouse utilization, etc.
3. **Data Relationships**: Join data across products, categories, warehouses, and stock
4. **Frontend Integration**: Use these endpoints to populate dashboard visualizations
