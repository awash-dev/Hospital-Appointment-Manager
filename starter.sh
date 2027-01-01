#!/bin/bash
# Hospital Appointment Manager - Starter Script

echo "===================================="
echo "  HOSPITAL APPOINTMENT MANAGER"
echo "===================================="
echo ""

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "ERROR: Java is not installed or not in PATH."
    echo "Please install JDK 17 or later."
    exit 1
fi

# Compile the project
echo "Compiling source files..."
javac -d out -sourcepath src src/Main.java 2> compile_errors.txt
if [ $? -ne 0 ]; then
    echo "Compilation failed. See compile_errors.txt for details."
    exit 1
fi
echo "Compilation successful."
echo ""

# Run the application
echo "Starting Hospital Appointment Manager..."
echo ""
java -cp out Main