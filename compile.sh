#!/bin/bash

echo "==============================================="
echo "           GOAL TRACKER - COMPILER"
echo "==============================================="

echo "Compiling Java files..."

# Compile all Java files
javac -d . src/main/*.java src/model/*.java src/services/*.java src/utils/*.java src/gui/*.java src/threads/*.java

if [ $? -eq 0 ]; then
    echo "✅ Compilation successful!"
    echo ""
    echo "To run the application, use:"
    echo "java main.GoalTrackerApp"
    echo ""
    echo "Or run: ./run.sh"
else
    echo "❌ Compilation failed!"
    echo "Please check the error messages above."
fi

echo "==============================================="
