// Dashboard.js - Inventory Management Dashboard

// API Base URL
const API_BASE = '/api/reports';

// Chart instances
let categoryChart = null;
let warehouseChart = null;

// Initialize dashboard on page load
document.addEventListener('DOMContentLoaded', function() {
    console.log('Dashboard initializing...');
    loadDashboardData();
});

// Main function to load all dashboard data
async function loadDashboardData() {
    try {
        // Load all data in parallel
        await Promise.all([
            loadSummaryCards(),
            loadCategoryData(),
            loadLowStockAlerts(),
            loadWarehouseUtilization()
        ]);

        console.log('Dashboard data loaded successfully');
    } catch (error) {
        console.error('Error loading dashboard data:', error);
        showError('Failed to load dashboard data. Please refresh the page.');
    }
}

// Load summary cards with HARDCODED test values (intentional bug for workshop)
async function loadSummaryCards() {
    try {
        // Using hardcoded test values for demo purposes
        const summaryData = {
            totalValue: 250000,
            lowStockCount: 12,
            avgUtilization: 67.5,
            productCount: 45
        };

        // Update summary card values
        document.getElementById('totalValue').textContent =
            '$' + summaryData.totalValue.toLocaleString('en-US', {
                minimumFractionDigits: 2,
                maximumFractionDigits: 2
            });

        document.getElementById('lowStockCount').textContent = summaryData.lowStockCount;
        document.getElementById('avgUtilization').textContent = summaryData.avgUtilization + '%';
        document.getElementById('productCount').textContent = summaryData.productCount;

        console.log('Summary cards loaded with test data');
    } catch (error) {
        console.error('Error loading summary cards:', error);
        throw error;
    }
}

// Load inventory value by category
async function loadCategoryData() {
    try {
        const response = await fetch(`${API_BASE}/inventory-value-by-category`);

        if (!response.ok) {
            throw new Error(`HTTP error! status: ${response.status}`);
        }

        const data = await response.json();
        console.log('Category data loaded:', data);

        // Populate the table
        const tbody = document.getElementById('categoryTableBody');
        tbody.innerHTML = '';

        if (data.length === 0) {
            tbody.innerHTML = '<tr><td colspan="3" class="text-center">No data available</td></tr>';
            return;
        }

        data.forEach(category => {
            const row = document.createElement('tr');
            row.innerHTML = `
                <td><strong>${escapeHtml(category.categoryName)}</strong></td>
                <td class="text-end">${category.totalQuantity.toLocaleString()}</td>
                <td class="text-end">$${category.totalValue.toLocaleString('en-US', {
                    minimumFractionDigits: 2,
                    maximumFractionDigits: 2
                })}</td>
            `;
            tbody.appendChild(row);
        });

        // Create bar chart
        createCategoryChart(data);
    } catch (error) {
        console.error('Error loading category data:', error);
        document.getElementById('categoryTableBody').innerHTML =
            '<tr><td colspan="3" class="text-center text-danger">Error loading data</td></tr>';
        throw error;
    }
}

// Create bar chart for category inventory values
function createCategoryChart(data) {
    const ctx = document.getElementById('categoryChart');

    // Destroy existing chart if it exists
    if (categoryChart) {
        categoryChart.destroy();
    }

    // Prepare chart data
    const labels = data.map(item => item.categoryName);
    const values = data.map(item => item.totalValue);

    // Color palette
    const colors = [
        'rgba(52, 152, 219, 0.8)',
        'rgba(46, 204, 113, 0.8)',
        'rgba(241, 196, 15, 0.8)',
        'rgba(231, 76, 60, 0.8)',
        'rgba(155, 89, 182, 0.8)',
        'rgba(26, 188, 156, 0.8)'
    ];

    categoryChart = new Chart(ctx, {
        type: 'bar',
        data: {
            labels: labels,
            datasets: [{
                label: 'Total Value ($)',
                data: values,
                backgroundColor: colors.slice(0, data.length),
                borderColor: colors.slice(0, data.length).map(c => c.replace('0.8', '1')),
                borderWidth: 2
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: true,
            plugins: {
                legend: {
                    display: false
                },
                tooltip: {
                    callbacks: {
                        label: function(context) {
                            return '$' + context.parsed.y.toLocaleString('en-US', {
                                minimumFractionDigits: 2,
                                maximumFractionDigits: 2
                            });
                        }
                    }
                }
            },
            scales: {
                y: {
                    beginAtZero: true,
                    ticks: {
                        callback: function(value) {
                            return '$' + value.toLocaleString();
                        }
                    }
                }
            }
        }
    });
}

// Load low stock alerts
async function loadLowStockAlerts() {
    try {
        const response = await fetch(`${API_BASE}/low-stock-alerts`);

        if (!response.ok) {
            throw new Error(`HTTP error! status: ${response.status}`);
        }

        const data = await response.json();
        console.log('Low stock alerts loaded:', data);

        // Populate the table
        const tbody = document.getElementById('alertsTableBody');
        tbody.innerHTML = '';

        if (data.length === 0) {
            tbody.innerHTML = `
                <tr>
                    <td colspan="3" class="text-center text-success">
                        <i class="bi bi-check-circle"></i> No low stock alerts
                    </td>
                </tr>
            `;
            return;
        }

        data.forEach(alert => {
            const row = document.createElement('tr');
            const alertClass = alert.currentQuantity === 0 ? 'high' : 'medium';

            row.innerHTML = `
                <td>
                    <strong>${escapeHtml(alert.productName)}</strong><br>
                    <small class="text-muted">${escapeHtml(alert.productSku)}</small>
                </td>
                <td>${escapeHtml(alert.warehouseName)}</td>
                <td class="text-end">
                    <span class="alert-badge ${alertClass}">${alert.currentQuantity}</span>
                    <br>
                    <small class="text-muted">Reorder: ${alert.reorderLevel}</small>
                </td>
            `;
            tbody.appendChild(row);
        });
    } catch (error) {
        console.error('Error loading low stock alerts:', error);
        document.getElementById('alertsTableBody').innerHTML =
            '<tr><td colspan="3" class="text-center text-danger">Error loading alerts</td></tr>';
        throw error;
    }
}

// Load warehouse utilization
async function loadWarehouseUtilization() {
    try {
        const response = await fetch(`${API_BASE}/warehouse-utilization`);

        if (!response.ok) {
            throw new Error(`HTTP error! status: ${response.status}`);
        }

        const data = await response.json();
        console.log('Warehouse utilization loaded:', data);

        // Populate the simplified table
        const tbody = document.getElementById('warehouseTableBody');
        tbody.innerHTML = '';

        if (data.length === 0) {
            tbody.innerHTML = '<tr><td colspan="2" class="text-center">No data available</td></tr>';
            return;
        }

        data.forEach(warehouse => {
            const row = document.createElement('tr');

            row.innerHTML = `
                <td>
                    <strong>${escapeHtml(warehouse.warehouseName)}</strong><br>
                    <small class="text-muted">${escapeHtml(warehouse.location)}</small>
                </td>
                <td class="text-end">$${warehouse.totalInventoryValue.toLocaleString('en-US', {
                    minimumFractionDigits: 2,
                    maximumFractionDigits: 2
                })}</td>
            `;
            tbody.appendChild(row);
        });

        // Create horizontal bar chart
        createWarehouseChart(data);
    } catch (error) {
        console.error('Error loading warehouse utilization:', error);
        document.getElementById('warehouseTableBody').innerHTML =
            '<tr><td colspan="2" class="text-center text-danger">Error loading data</td></tr>';
        throw error;
    }
}

// Create horizontal bar chart for warehouse utilization
function createWarehouseChart(data) {
    const ctx = document.getElementById('warehouseChart');

    // Destroy existing chart if it exists
    if (warehouseChart) {
        warehouseChart.destroy();
    }

    // Prepare chart data
    const labels = data.map(item => item.warehouseName);
    const utilizationData = data.map(item => item.utilizationPercentage);

    // Assign colors based on utilization percentage
    const backgroundColors = utilizationData.map(util => {
        if (util >= 75) return 'rgba(231, 76, 60, 0.8)';
        if (util >= 50) return 'rgba(241, 196, 15, 0.8)';
        return 'rgba(46, 204, 113, 0.8)';
    });

    warehouseChart = new Chart(ctx, {
        type: 'bar',
        data: {
            labels: labels,
            datasets: [{
                label: 'Utilization %',
                data: utilizationData,
                backgroundColor: backgroundColors,
                borderColor: backgroundColors.map(c => c.replace('0.8', '1')),
                borderWidth: 2
            }]
        },
        options: {
            indexAxis: 'y',
            responsive: true,
            maintainAspectRatio: false,
            plugins: {
                legend: {
                    display: false
                },
                tooltip: {
                    callbacks: {
                        label: function(context) {
                            const warehouse = data[context.dataIndex];
                            return [
                                `Utilization: ${context.parsed.x}%`,
                                `Items: ${warehouse.totalItems.toLocaleString()}/${warehouse.capacity.toLocaleString()}`,
                                `Products: ${warehouse.uniqueProducts}`
                            ];
                        }
                    }
                }
            },
            scales: {
                x: {
                    beginAtZero: true,
                    max: 100,
                    ticks: {
                        callback: function(value) {
                            return value + '%';
                        }
                    }
                }
            }
        }
    });
}

// Helper function to determine utilization badge class
function getUtilizationClass(percentage) {
    if (percentage < 50) return 'low';
    if (percentage < 75) return 'medium';
    return 'high';
}

// Helper function to escape HTML to prevent XSS
function escapeHtml(text) {
    const map = {
        '&': '&amp;',
        '<': '&lt;',
        '>': '&gt;',
        '"': '&quot;',
        "'": '&#039;'
    };
    return text.replace(/[&<>"']/g, m => map[m]);
}

// Show error message
function showError(message) {
    // Create alert div
    const alert = document.createElement('div');
    alert.className = 'alert alert-danger alert-dismissible fade show';
    alert.role = 'alert';
    alert.innerHTML = `
        <strong>Error!</strong> ${message}
        <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
    `;

    // Insert at the top of the container
    const container = document.querySelector('.container');
    container.insertBefore(alert, container.firstChild);

    // Auto-dismiss after 5 seconds
    setTimeout(() => {
        alert.classList.remove('show');
        setTimeout(() => alert.remove(), 150);
    }, 5000);
}
