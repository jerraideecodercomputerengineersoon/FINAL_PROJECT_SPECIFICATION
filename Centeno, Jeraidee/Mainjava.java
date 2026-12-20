/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package centenoriemann;

import java.util.Scanner;
import java.util.InputMismatchException;
import riemannsummodel.RiemannSumModel;
/**
 *
 * @author Asus
 */
public class Mainjava{
    

// Student: CENTENO, JERRAIDEE
public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("==============================================");
        System.out.println("           CENTENO, JERRAIDEE");
        System.out.println("       RIEMANN SUM AREA APPROXIMATOR");
        System.out.println("          LEFT / RIGHT / MIDPOINT");
        System.out.println("==============================================");

        try {

            System.out.println(
                "\nEnter f(x) = Ax^3 + Bx^2 + Cx + D"
            );

            System.out.print("Enter A: ");
            double a = input.nextDouble();

            System.out.print("Enter B: ");
            double b = input.nextDouble();

            System.out.print("Enter C: ");
            double c = input.nextDouble();

            System.out.print("Enter D: ");
            double d = input.nextDouble();

            System.out.print("\nLower Bound: ");
            double lower = input.nextDouble();

            System.out.print("Upper Bound: ");
            double upper = input.nextDouble();

            if (!Double.isFinite(a)
                    || !Double.isFinite(b)
                    || !Double.isFinite(c)
                    || !Double.isFinite(d)
                    || !Double.isFinite(lower)
                    || !Double.isFinite(upper)
                    || upper <= lower) {

                System.out.println("Invalid input!");
                return;
            }

            RiemannSumModel model =
                new RiemannSumModel(
                    a, b, c, d, lower, upper
                );

            System.out.printf(
                "\nf(x) = %.3fx^3 + %.3fx^2 + %.3fx + %.3f%n",
                model.getA(),
                model.getB(),
                model.getC(),
                model.getD()
            );

            // PARAMETRIC SWEEP
            int[] values = {4, 8, 16, 32, 64};

            System.out.println(
                "\nRIEMANN SUM PARAMETRIC SWEEP"
            );

            System.out.printf(
                "%-10s %-13s %-15s %-15s %-15s%n",
                "n",
                "Delta x",
                "Left Sum",
                "Right Sum",
                "Midpoint"
            );

            System.out.println(
                "---------------------------------------------------------------------"
            );

            for (int n : values) {

                double dx = model.getDeltaX(n);

                double left = model.getLeftSum(n);

                double right = model.getRightSum(n);

                double midpoint =
                    model.getMidpointSum(n);

                System.out.printf(
                    "%-10d %-13.5f %-15.5f %-15.5f %-15.5f%n",
                    n, dx, left, right, midpoint
                );
            }

            System.out.println(
                "\nADDITIONAL CALCULATIONS"
            );

            System.out.printf(
                "Exact Signed Integral: %.6f%n",
                model.getExactSignedIntegral()
            );

            System.out.println(
                "\nNote: Riemann sums approximate the signed integral."
            );

            System.out.println(
                "Geometric area may differ if the function crosses the x-axis."
            );

            System.out.println(
                "\nSimulation completed for CENTENO, JERRAIDEE."
            );

        } catch (InputMismatchException e) {

            System.out.println(
                "Error: Please enter numbers only."
            );

        } catch (IllegalArgumentException e) {

            System.out.println(
                "Error: " + e.getMessage()
            );

        } finally {
            input.close();
        }
    }
}