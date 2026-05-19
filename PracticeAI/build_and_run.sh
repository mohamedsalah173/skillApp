#!/bin/bash
# Compilation and Run Script for Skill Development App
# Linux/Mac Bash Script

echo "========================================"
echo "Building Skill Development App"
echo "========================================"

# Create bin directory
mkdir -p bin lib

# Download SQLite JDBC if not present
if [ ! -f lib/sqlite-jdbc-3.44.0.0.jar ]; then
    echo "Downloading SQLite JDBC driver..."
    curl -L -o lib/sqlite-jdbc-3.44.0.0.jar \
        https://github.com/xerial/sqlite-jdbc/releases/download/3.44.0.0/sqlite-jdbc-3.44.0.0.jar
fi

# Compile Java source files
echo "Compiling Java files..."
javac -d bin -cp "lib/*" src/Main.java src/models/*.java src/services/*.java src/database/*.java src/ui/*.java

if [ $? -ne 0 ]; then
    echo "Compilation failed!"
    exit 1
fi

echo "Compilation successful!"

# Run the application
echo "Starting application..."
java -cp "bin:lib/*" Main

