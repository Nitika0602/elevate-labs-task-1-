@echo off
echo Compiling Calculator...
javac Calculator.java
if %errorlevel% neq 0 (
    echo Error: Java compiler not found or compilation failed
    echo Please make sure Java JDK is installed and added to PATH
    pause
    exit /b 1
)

echo Compilation successful!
echo.
echo Running Calculator...
echo.
java Calculator
pause
