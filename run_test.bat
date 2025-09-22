@echo off
echo Compiling TestCalculator...
javac Calculator.java TestCalculator.java
if %errorlevel% neq 0 (
    echo Error: Java compiler not found or compilation failed
    echo Please make sure Java JDK is installed and added to PATH
    pause
    exit /b 1
)

echo Compilation successful!
echo.
echo Running Test...
echo.
java TestCalculator
pause
