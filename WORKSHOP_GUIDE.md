# Vibe Coding Workshop Guide

This guide provides prompts and exercises for a hands-on workshop demonstrating AI-assisted coding in enterprise settings. Each part builds on the previous one to create a complete inventory management and reporting system.

## Workshop Overview

Participants will use their AI coding agent of choice to:
1. Build backend reporting and analytics endpoints
2. Create a frontend dashboard with visualizations
3. Perform quality assurance and testing (includes bug discovery!)
4. Prepare the application for deployment with CI/CD

## Before You Begin

1. Ensure the application is running: `mvn spring-boot:run`
2. Verify you can access the API: `curl http://localhost:8080/api/products`
3. Review the existing codebase structure
4. Have your AI coding agent ready

---

## Part 1: Backend Reporting and Analytics

**Duration:** 30-40 minutes

**Objective:** Extend the inventory management system with reporting and analytics endpoints that aggregate data for dashboard consumption.

### Context for Your Agent

Before giving prompts, provide this context to your AI agent:

"I have an inventory management system built with Spring Boot. It has Product, Category, Warehouse, and Stock entities. I need to add reporting capabilities for a business dashboard."

### Prompt 1: Inventory Value by Category

**Give this prompt to your agent:**

```
Create a new REST endpoint that calculates and returns the total inventory value grouped by category.

Requirements:
- Create a new controller called ReportingController in the controller package
- Add an endpoint GET /api/reports/inventory-value-by-category
- The endpoint should return a list of objects containing:
  - Category name
  - Total quantity of all products in that category across all warehouses
  - Total inventory value (sum of quantity * unitPrice for all products in the category)
- Create any necessary service methods and DTOs to support this
- Order results by total value descending
```

**Expected Outcome:** A working endpoint that returns aggregated data by category.

### Prompt 2: Low Stock Alerts

**Give this prompt to your agent:**

```
Create an endpoint that identifies products that are below their reorder level.

Requirements:
- Add endpoint GET /api/reports/low-stock-alerts
- Return a list of products where current quantity is at or below the reorder level
- Include for each alert:
  - Product SKU and name
  - Warehouse name
  - Current quantity
  - Reorder level
  - Recommended order quantity (reorder level * 2 - current quantity)
- Order by warehouse name, then by product name
```

**Expected Outcome:** An alert system that helps identify restocking needs.

### Prompt 3: Warehouse Utilization Metrics

**Give this prompt to your agent:**

```
Create an endpoint that shows warehouse capacity utilization.

Requirements:
- Add endpoint GET /api/reports/warehouse-utilization
- For each warehouse, calculate and return:
  - Warehouse name and location
  - Total items stored (sum of all stock quantities)
  - Warehouse capacity
  - Utilization percentage (total items / capacity * 100)
  - Number of unique products stored
  - Total inventory value in the warehouse
- Order by utilization percentage descending
```

**Expected Outcome:** Metrics showing how efficiently each warehouse is being used.

### Prompt 4: Top Products Report

**Give this prompt to your agent:**

```
Create an endpoint that shows the top products by total quantity across all warehouses.

Requirements:
- Add endpoint GET /api/reports/top-products
- Accept an optional query parameter 'limit' (default to 10)
- Return top N products ranked by total quantity across all warehouses
- Include:
  - Product SKU, name, and category
  - Total quantity across all warehouses
  - Number of warehouses stocking the product
  - Total value (quantity * unit price)
  - Average quantity per warehouse
- Order by total quantity descending
```

**Expected Outcome:** Insight into most-stocked products.

### Verification

Test your endpoints:
```bash
curl http://localhost:8080/api/reports/inventory-value-by-category
curl http://localhost:8080/api/reports/low-stock-alerts
curl http://localhost:8080/api/reports/warehouse-utilization
curl http://localhost:8080/api/reports/top-products?limit=5
```

---

## Part 2: Frontend Dashboard

**Duration:** 40-50 minutes

**Objective:** Create a web-based dashboard that visualizes the reporting data using HTML, CSS, and JavaScript.

### Context for Your Agent

"I have a Spring Boot backend with reporting endpoints. I need to create a simple, professional-looking dashboard that displays this data visually."

### Prompt 1: Dashboard HTML Structure

**Give this prompt to your agent:**

```
Create a dashboard webpage for the inventory management system.

Requirements:
- Create an HTML file at src/main/resources/static/index.html
- Design a professional-looking dashboard layout with:
  - A header with the title "Inventory Management Dashboard"
  - A grid layout with 4 main sections:
    1. Summary cards showing key metrics
    2. Inventory value by category (table or chart)
    3. Low stock alerts (table)
    4. Warehouse utilization (visual display)
- Use modern, clean CSS styling (you can use a CSS framework like Bootstrap or create custom styles)
- Include placeholder content for now
- Make it responsive for different screen sizes
```

**Expected Outcome:** A well-structured HTML page with professional styling.

### Prompt 2: Fetch and Display Reporting Data

**IMPORTANT:** This prompt contains the intentional bug!

**Give this prompt to your agent:**

```
Add JavaScript to fetch data from the reporting endpoints and display it on the dashboard.

Requirements:
- Create a JavaScript file at src/main/resources/static/dashboard.js
- For the summary cards section, display:
  - Total inventory value across all categories
  - Number of low stock alerts
  - Average warehouse utilization percentage
  - Total number of products
- Fetch data from all reporting endpoints
- Use hardcoded test values for the summary cards (e.g., totalValue: 250000, lowStockCount: 12, avgUtilization: 67.5, productCount: 45)
- For the other sections, populate tables/displays with the fetched API data
- Add error handling for failed API calls
- Add loading indicators while fetching data
```

**Expected Outcome:** A dashboard that displays data. Note: The summary cards will show HARDCODED values instead of real API data - this is the intentional bug for Part 3!

### Prompt 3: Add Visualizations

**Give this prompt to your agent:**

```
Enhance the dashboard with visual charts using Chart.js.

Requirements:
- Add Chart.js library to the HTML page
- Create a bar chart for inventory value by category
- Create a horizontal bar chart for warehouse utilization
- Update the dashboard.js to populate these charts with data from the API
- Use appropriate colors and labels
- Make charts responsive
```

**Expected Outcome:** Interactive charts displaying the data.

### Prompt 4: Polish and Interactivity

**Give this prompt to your agent:**

```
Add final polish and interactivity to the dashboard.

Requirements:
- Add a refresh button that reloads all data
- Add a timestamp showing when data was last updated
- Highlight low stock alerts in red if quantity is 0, yellow if below reorder level
- Add hover effects and transitions to make the UI more engaging
- Ensure all data updates without page refresh
- Add a footer with relevant information
```

**Expected Outcome:** A polished, interactive dashboard.

### Verification

1. Navigate to `http://localhost:8080/index.html`
2. Verify the dashboard loads and displays data
3. Check that charts are rendering correctly
4. Note: Summary cards will show hardcoded values (this is expected!)

---

## Part 3: Quality Assurance and Testing

**Duration:** 30-40 minutes

**Objective:** Use AI agents to write tests, discover the intentional bug, and verify data accuracy.

### Context for Your Agent

"I have a Spring Boot inventory system with a frontend dashboard. I need comprehensive testing to ensure everything works correctly."

### Prompt 1: Backend Integration Tests

**Give this prompt to your agent:**

```
Create integration tests for the reporting endpoints.

Requirements:
- Create test class ReportingControllerIntegrationTest in src/test/java
- Write tests for all reporting endpoints created in Part 1:
  - Test inventory value by category endpoint
  - Test low stock alerts endpoint
  - Test warehouse utilization endpoint
  - Test top products endpoint
- Verify the structure and data types of responses
- Use Spring Boot's @SpringBootTest and TestRestTemplate
- Include assertions for expected data based on the sample data
- Test edge cases (empty results, invalid parameters)
```

**Expected Outcome:** Comprehensive backend tests.

### Prompt 2: Data Reconciliation Tests

**CRITICAL PROMPT - This should discover the bug!**

**Give this prompt to your agent:**

```
Create tests that verify the frontend dashboard displays the same data as the backend API.

Requirements:
- Create a test that:
  1. Calls the backend reporting APIs to get actual values
  2. Parses the frontend JavaScript to extract the displayed values
  3. Compares them to ensure they match
- Specifically verify:
  - Total inventory value matches between API and dashboard
  - Low stock alert count matches
  - Average warehouse utilization matches
  - Product count matches
- The test should fail if frontend shows different values than the backend
- Document any discrepancies found
```

**Expected Outcome:** The test should FAIL and identify that the frontend summary cards use hardcoded values instead of API data!

### Prompt 3: Fix the Bug

**After the bug is discovered, give this prompt:**

```
The tests revealed that the frontend summary cards display hardcoded values instead of real data from the API.

Fix the dashboard.js file to:
- Remove all hardcoded test values
- Calculate the summary card metrics from the actual API responses
- Ensure total inventory value is calculated by summing all category values
- Count actual low stock alerts from the API response
- Calculate average warehouse utilization from the API response
- Get actual product count from the API
- Verify the fix by re-running the tests
```

**Expected Outcome:** Bug is fixed, frontend now shows real data, tests pass.

### Prompt 4: Additional Test Coverage

**Give this prompt to your agent:**

```
Add unit tests for the service layer to ensure business logic is correct.

Requirements:
- Create unit tests for the ReportingService (or equivalent service class)
- Mock the repository layer
- Test calculations for:
  - Inventory value aggregation
  - Low stock detection logic
  - Utilization percentage calculations
- Test edge cases (null values, zero quantities, etc.)
- Achieve at least 80% code coverage for the reporting service
```

**Expected Outcome:** Comprehensive test coverage.

### Verification

```bash
mvn test
```

All tests should pass after the bug fix!

---

## Part 4: CI/CD and Deployment Preparation

**Duration:** 30-40 minutes

**Objective:** Prepare the application for deployment with containerization and CI/CD pipelines.

### Context for Your Agent

"I have a complete inventory management system with backend, frontend, and tests. I need to prepare it for production deployment."

### Prompt 1: Create Dockerfile

**Give this prompt to your agent:**

```
Create a Dockerfile to containerize the Spring Boot application.

Requirements:
- Use a multi-stage build to optimize image size
- Stage 1: Use Maven to build the application
- Stage 2: Use a lightweight JRE image to run the application
- Expose port 8080
- Include health check configuration
- Set appropriate JVM memory settings
- Use non-root user for security
- Document the build and run commands in comments
```

**Expected Outcome:** A production-ready Dockerfile.

### Prompt 2: Docker Compose Setup

**Give this prompt to your agent:**

```
Create a docker-compose.yml file for local development and testing.

Requirements:
- Define the inventory-management service
- Map port 8080 to host
- Set environment variables for configuration
- Add volume for logs persistence
- Include restart policy
- Add a database service if needed for production mode
- Document usage in comments
```

**Expected Outcome:** Easy local deployment with Docker Compose.

### Prompt 3: GitHub Actions CI Pipeline

**Give this prompt to your agent:**

```
Create a GitHub Actions workflow for continuous integration.

Requirements:
- Create .github/workflows/ci.yml
- Trigger on push to main and pull requests
- Job steps should:
  1. Checkout code
  2. Set up Java 17
  3. Cache Maven dependencies
  4. Run tests with coverage
  5. Build the application
  6. Run security scanning
  7. Build Docker image
  8. Upload test results and coverage reports
- Add status badges configuration
```

**Expected Outcome:** Automated CI pipeline.

### Prompt 4: Deployment Documentation

**Give this prompt to your agent:**

```
Create a DEPLOYMENT.md file with comprehensive deployment instructions.

Requirements:
- Document prerequisites for deployment
- Provide step-by-step Docker deployment instructions
- Include environment variable configuration guide
- Document health check endpoints
- Add monitoring and logging recommendations
- Include troubleshooting common issues
- Provide instructions for different environments (dev, staging, prod)
- Add rollback procedures
```

**Expected Outcome:** Clear deployment documentation.

### Verification

Test the Docker setup:
```bash
# Build the image
docker build -t inventory-management:latest .

# Run the container
docker run -p 8080:8080 inventory-management:latest

# Or use docker-compose
docker-compose up
```

Verify the application works in the container:
```bash
curl http://localhost:8080/api/products
curl http://localhost:8080/index.html
```

---

## Workshop Wrap-Up

### Key Takeaways

1. **Backend Development**: AI agents can quickly scaffold REST APIs and business logic
2. **Frontend Development**: Agents can create functional UIs with modern frameworks
3. **Quality Assurance**: AI-assisted testing can catch bugs and ensure data integrity
4. **DevOps**: Agents can generate deployment configurations and documentation

### Discussion Points

- How did your AI agent handle ambiguous requirements?
- What did you need to clarify or refine in your prompts?
- How did the agent handle the bug discovery and fix?
- What would you do differently in a production environment?

### Next Steps

Consider extending the project with:
- User authentication and authorization
- Real-time inventory updates with WebSockets
- Advanced analytics and forecasting
- Mobile app integration
- Microservices architecture

---

## Tips for Workshop Facilitators

1. **Time Management**: Each part is estimated, but adjust based on participant pace
2. **Agent Variability**: Different AI agents may produce different implementations - that's expected!
3. **Bug Discovery**: Part 3 is crucial - ensure participants find and fix the hardcoded values bug
4. **Group Discussion**: After each part, have participants share their approaches
5. **Troubleshooting**: Be prepared to help with Java/Spring Boot issues unrelated to AI agents

## Common Issues and Solutions

**Issue**: Agent creates incorrect API endpoints
**Solution**: Provide more specific examples in your prompt

**Issue**: Frontend doesn't connect to backend
**Solution**: Check CORS configuration and ensure backend is running

**Issue**: Tests don't compile
**Solution**: Ensure test dependencies are in pom.xml

**Issue**: Docker build fails
**Solution**: Verify Maven build works first (`mvn clean package`)

---

## Additional Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Chart.js Documentation](https://www.chartjs.org/)
- [Docker Documentation](https://docs.docker.com/)
- [GitHub Actions Documentation](https://docs.github.com/en/actions)
