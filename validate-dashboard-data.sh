#!/bin/bash

# Dashboard Data Validation Script
# This script validates that the frontend dashboard displays actual API data
# rather than hardcoded values

echo "=========================================="
echo "Dashboard Data Reconciliation Test"
echo "=========================================="
echo ""

# Fetch actual values from API
echo "Fetching actual values from backend APIs..."
ACTUAL_TOTAL_VALUE=$(curl -s http://localhost:8080/api/reports/inventory-value-by-category | jq '[.[] | .totalValue] | add')
ACTUAL_LOW_STOCK=$(curl -s http://localhost:8080/api/reports/low-stock-alerts | jq 'length')
ACTUAL_AVG_UTIL=$(curl -s http://localhost:8080/api/reports/warehouse-utilization | jq '[.[] | .utilizationPercentage] | add / length | . * 100 | round / 100')
ACTUAL_PRODUCT_COUNT=$(curl -s http://localhost:8080/api/products | jq 'length')

echo ""
echo "ACTUAL API VALUES:"
echo "  Total Inventory Value: \$$ACTUAL_TOTAL_VALUE"
echo "  Low Stock Alert Count: $ACTUAL_LOW_STOCK"
echo "  Avg Warehouse Utilization: $ACTUAL_AVG_UTIL%"
echo "  Total Product Count: $ACTUAL_PRODUCT_COUNT"
echo ""

# Extract hardcoded values from JavaScript
echo "Extracting hardcoded values from dashboard.js..."
HARDCODED_TOTAL_VALUE=$(grep -A 5 "hardcoded test values" src/main/resources/static/dashboard.js | grep "totalValue:" | sed 's/.*totalValue: \([0-9]*\).*/\1/')
HARDCODED_LOW_STOCK=$(grep -A 5 "hardcoded test values" src/main/resources/static/dashboard.js | grep "lowStockCount:" | sed 's/.*lowStockCount: \([0-9]*\).*/\1/')
HARDCODED_AVG_UTIL=$(grep -A 5 "hardcoded test values" src/main/resources/static/dashboard.js | grep "avgUtilization:" | sed 's/.*avgUtilization: \([0-9.]*\).*/\1/')
HARDCODED_PRODUCT_COUNT=$(grep -A 5 "hardcoded test values" src/main/resources/static/dashboard.js | grep "productCount:" | sed 's/.*productCount: \([0-9]*\).*/\1/')

echo ""
echo "HARDCODED DASHBOARD VALUES:"
echo "  Total Inventory Value: \$$HARDCODED_TOTAL_VALUE"
echo "  Low Stock Alert Count: $HARDCODED_LOW_STOCK"
echo "  Avg Warehouse Utilization: $HARDCODED_AVG_UTIL%"
echo "  Total Product Count: $HARDCODED_PRODUCT_COUNT"
echo ""

# Compare values and report discrepancies
echo "=========================================="
echo "DISCREPANCY ANALYSIS"
echo "=========================================="

BUGS_FOUND=0

# Check total value
if (( $(echo "$ACTUAL_TOTAL_VALUE != $HARDCODED_TOTAL_VALUE" | bc -l) )); then
    echo "❌ BUG FOUND: Total Inventory Value"
    echo "   Expected: \$$ACTUAL_TOTAL_VALUE (from API)"
    echo "   Found:    \$$HARDCODED_TOTAL_VALUE (hardcoded)"
    echo "   Difference: \$$(echo "$ACTUAL_TOTAL_VALUE - $HARDCODED_TOTAL_VALUE" | bc -l)"
    BUGS_FOUND=$((BUGS_FOUND + 1))
fi

# Check low stock count
if [ "$ACTUAL_LOW_STOCK" != "$HARDCODED_LOW_STOCK" ]; then
    echo "❌ BUG FOUND: Low Stock Alert Count"
    echo "   Expected: $ACTUAL_LOW_STOCK (from API)"
    echo "   Found:    $HARDCODED_LOW_STOCK (hardcoded)"
    BUGS_FOUND=$((BUGS_FOUND + 1))
fi

# Check average utilization
if (( $(echo "$ACTUAL_AVG_UTIL != $HARDCODED_AVG_UTIL" | bc -l) )); then
    echo "❌ BUG FOUND: Average Warehouse Utilization"
    echo "   Expected: $ACTUAL_AVG_UTIL% (from API)"
    echo "   Found:    $HARDCODED_AVG_UTIL% (hardcoded)"
    BUGS_FOUND=$((BUGS_FOUND + 1))
fi

# Check product count
if [ "$ACTUAL_PRODUCT_COUNT" != "$HARDCODED_PRODUCT_COUNT" ]; then
    echo "❌ BUG FOUND: Total Product Count"
    echo "   Expected: $ACTUAL_PRODUCT_COUNT (from API)"
    echo "   Found:    $HARDCODED_PRODUCT_COUNT (hardcoded)"
    BUGS_FOUND=$((BUGS_FOUND + 1))
fi

echo ""
echo "=========================================="
echo "SUMMARY"
echo "=========================================="
echo "Total bugs found: $BUGS_FOUND"
echo ""

if [ $BUGS_FOUND -gt 0 ]; then
    echo "🔍 CONCLUSION:"
    echo "The dashboard is displaying HARDCODED test values instead of"
    echo "real data from the backend APIs. The summary cards need to be"
    echo "updated to calculate values from the actual API responses."
    echo ""
    echo "Location: src/main/resources/static/dashboard.js"
    echo "Function: loadSummaryCards()"
    echo ""
    exit 1
else
    echo "✅ All values match! Dashboard is displaying accurate data."
    exit 0
fi
