# Calculator Project

A simple yet functional calculator application built with Java Swing that provides a graphical user interface (GUI) for performing basic arithmetic operations.

## Project Structure

- **Calculator.java** - Core calculator logic containing static methods for arithmetic operations (add, subtract, multiply, divide)
- **CalculatorGUI.java** - GUI implementation using Swing framework with an interactive button-based interface

## Features

- **Basic Arithmetic Operations**: Addition, subtraction, multiplication, and division
- **User-Friendly Interface**: Grid-based button layout with a display text field
- **Advanced Features**:
  - Clear (C) button to reset the calculator
  - Backspace (←) button to remove the last digit
  - Toggle sign (±) button to switch between positive and negative numbers
  - Decimal point support for floating-point calculations
  - Error handling for invalid operations (e.g., division by zero)

## Requirements

- Java Development Kit (JDK) 8 or higher
- Swing library (included with standard JDK)

## Compilation

```bash
javac Calculator.java
javac CalculatorGUI.java
```

## Running the Application

```bash
java CalculatorGUI
```

The calculator window will open with a 4-row button grid for numbers, operators, and functions.

## How to Use

1. **Enter Numbers**: Click number buttons (0-9) to enter values
2. **Perform Operations**: Click an operator (+, -, *, /) to select an operation
3. **Get Results**: Click the equals (=) button to compute the result
4. **Clear**: Use the C button to clear and reset the calculator
5. **Backspace**: Use the ← button to delete the last digit
6. **Toggle Sign**: Use the ± button to change the sign of the current number

## Error Handling

- Division by zero is prevented with an error dialog
- Invalid number formats are caught and reported
- Decimal point validation prevents multiple dots in a single number

## License

This project is open source and available for educational purposes.
