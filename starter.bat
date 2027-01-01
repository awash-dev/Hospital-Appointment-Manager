@echo off
title Hospital Appointment Manager - Starter

echo ====================================
echo   HOSPITAL APPOINTMENT MANAGER
echo ====================================
echo.

REM Check if Java is installed
java -version >nul 2>&1
if errorlevel 1 (
    echo ERROR: Java is not installed or not in PATH.
    echo Please install JDK 17 or later.
    pause
    exit /b 1
)

REM Compile the project
echo Compiling source files...
javac -d out -sourcepath src src/Main.java 2>compile_errors.txt
if errorlevel 1 (
    echo Compilation failed. See compile_errors.txt for details.
    pause
    exit /b 1
)
echo Compilation successful.
echo.

REM Run the application
echo Starting Hospital Appointment Manager...
echo.
java -cp out Main

pause