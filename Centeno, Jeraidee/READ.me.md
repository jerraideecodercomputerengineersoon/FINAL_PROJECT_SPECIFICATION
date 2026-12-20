# CENTENO, JERRAIDEE
## Riemann Sum Area Approximator (Left, Right & Midpoint)

**Course:** Programming Logic and Design (CpE and ECE)  
**Subject Area:** Calculus 1 & Pre-Calculus for Engineers  
**Programming Language:** Java  
**IDE:** Apache NetBeans

## Project Description

This project approximates the area under a curve using Riemann sums. It uses three methods: left-endpoint, right-endpoint, and midpoint approximations.

The interval is divided into smaller subintervals. The area of the rectangles formed by the selected sample points is then added to estimate the area under the curve. The project demonstrates numerical area approximation as a bridge to Integral Calculus.

## Mathematical Formulas

For an interval \([a,b]\) divided into \(n\) equal subintervals, the width of each subinterval is:

\[
\Delta x = \frac{b-a}{n}
\]

### Left Riemann Sum

\[
L_n = \Delta x \sum_{i=0}^{n-1} f(a+i\Delta x)
\]

### Right Riemann Sum

\[
R_n = \Delta x \sum_{i=1}^{n} f(a+i\Delta x)
\]

### Midpoint Riemann Sum

\[
M_n = \Delta x \sum_{i=0}^{n-1}
f\left(a+\left(i+\frac{1}{2}\right)\Delta x\right)
\]

**Where:**

- \(f(x)\) = function being evaluated
- \(a\) = lower limit of the interval
- \(b\) = upper limit of the interval
- \(n\) = number of subintervals
- \(\Delta x\) = width of each subinterval
- \(L_n\) = left Riemann sum approximation
- \(R_n\) = right Riemann sum approximation
- \(M_n\) = midpoint Riemann sum approximation

## Main Features

The assigned project topic covers:

- Approximating the area under a specified function over an interval.
- Computing left-endpoint, right-endpoint, and midpoint Riemann sums.
- Dividing the interval into \(n\) subintervals.
- Comparing the three approximations.
- Using loops and arrays for repeated calculations.
- Performing a parametric sweep to examine how the approximations change as the number of subintervals changes.
- Displaying results in a clear, formatted console table.

**Note:** The exact supported functions, input options, and sweep settings should match the submitted Java implementation.

## OOP Implementation

The course project requires at least two separate Java classes:

- **Model/Solver class** – Stores the mathematical parameters and contains the Riemann sum calculation methods. It should not contain `Scanner` input calls.
- **`Main.java`** – Handles user interaction, menus, input, and formatted console output.

The implementation should demonstrate:

- Private attributes for encapsulation.
- A default constructor.
- A parameterized constructor that initializes values through validation setters.
- Getters and validated setters.
- At least five modular computational methods in the model class.
- A parametric sweep using arrays or loops.

## How to Run

1. Open Apache NetBeans.
2. Open the Centeno Java project.
3. Confirm that the Java source files are in the correct package.
4. Run the project's `Main.java` driver class.

**Note:** Update this section with the exact project name, package name, and model-class filename used in the final implementation.

## AI Assistance Disclosure

**Complete this section based on the actual use of AI.** Identify which parts of the project were AI-assisted and explain how the Riemann sum formulas and program results were checked.

Suggested format:

> AI assistance was used for [list the actual assisted tasks]. The formulas and program results were checked by [describe the actual verification method]. The student reviewed and tested the implementation and is responsible for understanding the code.

## Verification and Testing

Before submission, verify the program by:

- Testing valid interval limits and subinterval counts.
- Checking that invalid inputs are handled with clear feedback.
- Comparing left, right, and midpoint results with hand calculations or a trusted calculator.
- Confirming that the parametric sweep produces the expected rows and values.
- Checking that the console table is properly formatted.
- Making sure the README accurately describes the submitted source code.

## Submission

Include the Java source files and this `README.md` in the GitHub repository. Submit the repository link through Google Classroom as instructed.

Be prepared to explain the class design, Riemann sum formulas, validation rules, and parametric sweep during the live oral defense.
