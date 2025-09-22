# Java Console Calculator

A simple calculator program I built for my Java internship task at Elevate & Labs. It's a console-based application that can perform basic math operations.

## What it does
- Addition, subtraction, multiplication, and division
- Easy to use menu system
- Handles errors like division by zero
- Lets you do multiple calculations without restarting
- Input validation to prevent crashes

## How to run it

First, you need to install Java if you don't have it:
1. Download Java JDK from https://adoptium.net/ or Oracle's website
2. Install it and make sure it's added to your PATH
3. Open Command Prompt and check if Java works by typing `java -version`

Once Java is installed, you can either:

**Option 1: Use the batch files (easier)**
- Double-click `run_calculator.bat` to run the main calculator
- Double-click `run_test.bat` to run the test

**Option 2: Use Command Prompt**
1. Compile: `javac Calculator.java`
2. Run: `java Calculator`

## Example of how it works

When you run it, you'll see a menu like this:

```
========================================
    Welcome to Java Console Calculator
========================================

Please select an operation:
1. Addition (+)
2. Subtraction (-)
3. Multiplication (*)
4. Division (/)
5. Exit

Enter your choice (1-5): 1

--- ADDITION ---
Enter first number: 10
Enter second number: 5
Result: 10.0 + 5.0 = 15.0
```

Just pick a number from 1-5, enter your numbers, and get the result. You can keep calculating until you choose option 5 to exit.

## What I learned

Building this calculator helped me understand:
- How to use Scanner for getting user input
- Exception handling with try-catch blocks
- Switch statements and loops
- Method organization and clean code structure

## Files included
- `Calculator.java` - The main calculator program
- `TestCalculator.java` - A simple test file to check if methods work correctly
- `run_calculator.bat` - Windows batch file to easily run the calculator
- `run_test.bat` - Windows batch file to run the tests

This was my first real Java project, so I focused on making it simple but functional. The code handles common errors like division by zero and invalid input, which was good practice for learning Java basics.
