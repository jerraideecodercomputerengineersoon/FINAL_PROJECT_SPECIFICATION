/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package riemannsummodel;

/**
 *
 * @author Asus
 */
public class RiemannSumModel {

    /**
     * @param args the command line arguments
     */
// Student: CENTENO, JERRAIDEE
// Project: Riemann Sum Area Approximator

    // PRIVATE ATTRIBUTES
    private double A;
    private double B;
    private double C;
    private double D;

    private double lowerBound;
    private double upperBound;

    // DEFAULT CONSTRUCTOR
    public RiemannSumModel() {
        A = 0.0;
        B = 0.0;
        C = 1.0;
        D = 0.0;

        lowerBound = 0.0;
        upperBound = 1.0;
    }

    // PARAMETERIZED CONSTRUCTOR
    public RiemannSumModel(
            double A, double B, double C, double D,
            double lowerBound, double upperBound) {

        this();

        setA(A);
        setB(B);
        setC(C);
        setD(D);
        setBounds(lowerBound, upperBound);
    }

    // VALIDATED SETTERS
    public void setA(double value) {
        if (Double.isFinite(value)) {
            A = value;
        } else {
            System.out.println("Invalid A!");
        }
    }

    public void setB(double value) {
        if (Double.isFinite(value)) {
            B = value;
        } else {
            System.out.println("Invalid B!");
        }
    }

    public void setC(double value) {
        if (Double.isFinite(value)) {
            C = value;
        } else {
            System.out.println("Invalid C!");
        }
    }

    public void setD(double value) {
        if (Double.isFinite(value)) {
            D = value;
        } else {
            System.out.println("Invalid D!");
        }
    }

    public void setBounds(double lower, double upper) {

        if (Double.isFinite(lower)
                && Double.isFinite(upper)
                && upper > lower) {

            lowerBound = lower;
            upperBound = upper;

        } else {
            System.out.println("Invalid interval!");
        }
    }

    // GETTERS
    public double getA() {
        return A;
    }

    public double getB() {
        return B;
    }

    public double getC() {
        return C;
    }

    public double getD() {
        return D;
    }

    public double getLowerBound() {
        return lowerBound;
    }

    public double getUpperBound() {
        return upperBound;
    }

    // FUNCTION
    // f(x) = Ax^3 + Bx^2 + Cx + D
    public double getFunctionValue(double x) {

        if (!Double.isFinite(x)) {
            throw new IllegalArgumentException(
                "X must be a finite number."
            );
        }

        return A * x * x * x
                + B * x * x
                + C * x + D;
    }

    // VALIDATE SUBINTERVALS
    private void validateN(int n) {

        if (n <= 0) {
            throw new IllegalArgumentException(
                "Number of subintervals must be positive."
            );
        }
    }

    // WIDTH OF EACH SUBINTERVAL
    public double getDeltaX(int n) {

        validateN(n);

        return (upperBound - lowerBound) / n;
    }

    // LEFT RIEMANN SUM
    public double getLeftSum(int n) {

        validateN(n);

        double dx = getDeltaX(n);
        double sum = 0.0;

        for (int i = 0; i < n; i++) {

            double x = lowerBound + i * dx;

            sum += getFunctionValue(x);
        }

        return sum * dx;
    }

    // RIGHT RIEMANN SUM
    public double getRightSum(int n) {

        validateN(n);

        double dx = getDeltaX(n);
        double sum = 0.0;

        for (int i = 1; i <= n; i++) {

            double x = lowerBound + i * dx;

            sum += getFunctionValue(x);
        }

        return sum * dx;
    }

    // MIDPOINT RIEMANN SUM
    public double getMidpointSum(int n) {

        validateN(n);

        double dx = getDeltaX(n);
        double sum = 0.0;

        for (int i = 0; i < n; i++) {

            double midpoint =
                lowerBound + (i + 0.5) * dx;

            sum += getFunctionValue(midpoint);
        }

        return sum * dx;
    }

    // EXACT SIGNED INTEGRAL FOR COMPARISON
    public double getExactSignedIntegral() {

        return primitive(upperBound)
                - primitive(lowerBound);
    }

    // ANTIDERIVATIVE
    private double primitive(double x) {

        return (A * Math.pow(x, 4) / 4.0)
                + (B * Math.pow(x, 3) / 3.0)
                + (C * x * x / 2.0)
                + (D * x);
    }
}
