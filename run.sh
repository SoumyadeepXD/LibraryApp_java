#!/bin/bash
# Library Management System - Startup Script

set -e

echo "Starting Library Management System..."
echo "===================================="

# Build if needed
if [ ! -f "target/java-1.0-SNAPSHOT.jar" ]; then
    echo "Building project..."
    ./mvnw clean package -DskipTests -q
    echo "Build successful"
fi

echo "Launching UI..."
echo ""
echo "Features:"
echo "  - Search books by barcode (101, 102)"
echo "  - Find members (M001, M002)"
echo "  - Issue and return books"
echo "  - View transaction logs"
echo ""
echo "===================================="
echo ""

# Run the application
./mvnw -q org.openjfx:javafx-maven-plugin:0.0.8:run -DskipTests
