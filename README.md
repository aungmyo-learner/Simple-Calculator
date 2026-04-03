# Simple Calculator

> A console-based Java application designed to perform badic arithmetic operations.

---

## Overview

**Simple Calculator** is a Java console application.
* It performs arithmetic operation two numbers and returns the result.

---

## Features
* Addition (+)
* Subtraction (-)
* Multiplication (*)
* Division (/)
* Modulus (%)
* Handles divison by zero safely

---

## Architecture & Design

This projcet follows aa **Layered Architecture** to separation concers:

Presentation (UI)
	↓
Controller (Flow Control)
	↓
Service (Logic)

### Key Design Principles

* Separation of Concerns
* Clear responibility per layer
* Simple and maintainable structure

---

## Tech Stack

* Java

---

## How to Run

```bash
# Clone repository
git clone https://github.com/aungmyo-learner/Simple-Calculator.git

# Open in IDE (Eclipse / InteliJ)

# Run main class
SimpleCalculator.java
```
---

## Example OUtput

```
Enter the number: 10

Select the Operator (+-*/%) : /

Enter the number: 0

result: Can divisble by zero.
```
---

## Core Logic Higlights

* + → number1 + number2
* - → number1 - number2
* * → number1 * number2
* / → valid only if number2 !=0
* % → valid only if number2 !=0

---

## Future Improvements
* Support multiple numbers
* Add GUI version (JavaFX / Swing)
* Support batch input (multiple numbers)
* Export results to file (CSV / TXT)

---

Screenshots (Optonal)

*Add screenshots here if available*

---

## Author
**Aung Myo**

---

## What I Learned

* Designing layered archiecture
* Writing clean and maintainable Java code
* Applying basic methmatical logic in programming

---
