@echo off
echo ===============================================
echo            GOAL TRACKER - COMPILER
echo ===============================================

echo Compiling Java files...

javac -d . src/main/*.java src/model/*.java src/services/*.java src/utils/*.java src/gui/*.java src/threads/*.java

if %errorlevel% equ 0 (
    echo ✅ Compilation successful!
    echo.
    echo To run the application, use:
    echo java main.GoalTrackerApp
    echo.
    echo Or run: run.bat
) else (
    echo ❌ Compilation failed!
    echo Please check the error messages above.
)

echo ===============================================
pause
