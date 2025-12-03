# System Architecture

## Overview

This inventory management system follows a standard layered architecture pattern commonly used in Spring Boot applications.

## Architecture Layers

```
┌─────────────────────────────────────┐
│     REST Controllers Layer          │  (HTTP Endpoints)
├─────────────────────────────────────┤
│       Service Layer                 │  (Business Logic)
├─────────────────────────────────────┤
│     Repository Layer                │  (Data Access)
├─────────────────────────────────────┤
│      Domain Models                  │  (Entities)
├─────────────────────────────────────┤
│       H2 Database                   │  (In-Memory)
└─────────────────────────────────────┘
```

## Domain Model

### Core Entities

1. **Category**
   - Represents product categories (Electronics, Furniture, etc.)
   - Has a one-to-many relationship with Products

2. **Product**
   - Represents items in the catalog
   - Contains SKU, name, description, and unit price
   - Belongs to one Category
   - Linked to multiple Stock entries

3. **Warehouse**
   - Represents physical storage locations
   - Contains name, location, and capacity
   - Linked to multiple Stock entries

4. **Stock**
   - Junction entity linking Products to Warehouses
   - Tracks quantity and reorder levels
   - Ensures unique product-warehouse combinations

### Entity Relationships

```
Category (1) ────< (N) Product
                        │
                        │
                        │ (N)
                        │
                      Stock
                        │
                        │ (N)
                        │
Warehouse (1) ──────< (N)
```

## Layer Responsibilities

### Controller Layer
- Handles HTTP requests/responses
- Input validation
- Maps requests to service methods
- Returns appropriate HTTP status codes

### Service Layer
- Contains business logic
- Validates business rules
- Coordinates between repositories
- Throws meaningful exceptions

### Repository Layer
- Extends JpaRepository for CRUD operations
- Provides custom query methods
- Handles data persistence

### Domain Model Layer
- Defines entity structure
- Contains JPA annotations
- Includes validation constraints

## Key Design Decisions

### In-Memory Database
- Uses H2 for simplicity and workshop portability
- Data resets on each restart (suitable for demos)
- No external database setup required

### Data Initialization
- Automatic sample data loading on startup
- Provides realistic test data
- Enables immediate API testing

### RESTful API Design
- Resource-based URLs
- Standard HTTP methods (GET, POST, PUT, DELETE)
- JSON request/response format
- Appropriate HTTP status codes

## Extensibility Points

The architecture is designed to be easily extended for workshop activities:

1. **Reporting Layer** - Can be added above Service layer
2. **Analytics Services** - Can aggregate data from multiple repositories
3. **Frontend Integration** - RESTful API ready for any frontend framework
4. **Additional Entities** - Easy to add new domain models
5. **Custom Queries** - Repository layer supports custom JPA queries

## Technology Stack

- **Framework**: Spring Boot 3.2.0
- **Language**: Java 17
- **Database**: H2 (in-memory)
- **ORM**: Spring Data JPA / Hibernate
- **Build Tool**: Maven
- **Validation**: Jakarta Bean Validation
