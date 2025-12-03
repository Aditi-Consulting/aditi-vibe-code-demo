# Inventory Management System - Workshop Demo

This is a foundational Spring Boot application designed for vibe coding workshops in enterprise settings. It provides a simple inventory management system that serves as a starting point for hands-on sessions using AI coding agents.

## Overview

This application provides a RESTful API for managing inventory across multiple warehouses. It includes:

- Product catalog management
- Category organization
- Multi-warehouse inventory tracking
- Stock level monitoring

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- Your favorite IDE (IntelliJ IDEA, Eclipse, VS Code, etc.)
- An AI coding agent (GitHub Copilot, Claude Code, Cursor, etc.)

## Quick Start

1. Clone this repository
2. Navigate to the project directory
3. Run the application:

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## Database Access

This application uses an in-memory H2 database. You can access the H2 console at:

```
http://localhost:8080/h2-console
```

Connection details:
- JDBC URL: `jdbc:h2:mem:inventorydb`
- Username: `sa`
- Password: (leave blank)

## Sample Data

The application automatically loads sample data on startup, including:
- 4 product categories
- 3 warehouses
- 12 products
- Stock levels across all warehouses

## Available Endpoints

The API provides the following main endpoints:

- `/api/categories` - Manage product categories
- `/api/warehouses` - Manage warehouse locations
- `/api/products` - Manage product catalog
- `/api/stock` - Manage inventory levels

For detailed API documentation, see [API_REFERENCE.md](API_REFERENCE.md)

## Workshop Structure

This repository is designed for a multi-part workshop on vibe coding. See [WORKSHOP_GUIDE.md](WORKSHOP_GUIDE.md) for detailed prompts and exercises for:

1. **Part 1**: Building backend reporting and analytics features
2. **Part 2**: Creating a frontend dashboard with visualizations
3. **Part 3**: Quality assurance and testing (includes a bug hunt!)
4. **Part 4**: CI/CD and deployment preparation

## Architecture

For system architecture and design details, see [ARCHITECTURE.md](ARCHITECTURE.md)

## Testing the API

You can test the API using curl, Postman, or any HTTP client:

```bash
# Get all products
curl http://localhost:8080/api/products

# Get all warehouses
curl http://localhost:8080/api/warehouses

# Get stock levels
curl http://localhost:8080/api/stock
```

## Building for Production

To build a production-ready JAR:

```bash
mvn clean package
```

The JAR file will be created in the `target` directory.

## License

This project is provided as-is for educational purposes.
