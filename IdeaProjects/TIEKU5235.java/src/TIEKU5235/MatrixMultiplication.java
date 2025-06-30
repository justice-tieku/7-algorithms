package TIEKU5235;/*
        EXAMPLE 4
     ALGORITHM:
 Problem: Multiply two n×n matrices
Input: Matrices A and B (both of size n×n)
Output: Matrix C = A × B
Method: Definition-based triple nested loop

Pseudocode
ALGORITHM TIEKU5235.MatrixMultiplication(A[0..n-1, 0..n-1], B[0..n-1, 0..n-1])
    for i ← 0 to n-1 do
        for j ← 0 to n-1 do
            C[i,j] ← 0.0
            for k ← 0 to n-1 do
                C[i,j] ← C[i,j] + A[i,k] × B[k,j]
    return C


Flowchart
START
  │
  ▼
[Initialize i = 0]
  │
  ▼
┌─────────────────────┐
│   Is i < n?         │◄───┐
└─────────┬───────────┘    │
  │ Yes   │ No             │
  ▼       ▼                │
[Initialize j = 0]      [Return C]
  │                       │
  ▼                       │
┌─────────────────────┐   │
│   Is j < n?         │   │
└─────────┬───────────┘   │
  │ Yes   │ No            │
  ▼       ▼               │
[C[i,j] ← 0.0]           │
  │                      │
  ▼                      │
[Initialize k = 0]       │
  │                      │
  ▼                      │
┌─────────────────────┐  │
│   Is k < n?         │  │
└─────────┬───────────┘  │
  │ Yes   │ No           │
  ▼       ▼              │
[C[i,j] += A[i,k]×B[k,j]]│
  │       │              │
  │       ▼              │
  │    [k++]─────────────┘
  │                      │
  ▼                      │
[j++]────────────────────┘
  │
  ▼
[i++]
  │
  └───────────────────────┘
 */

import java.util.Scanner;
import java.util.InputMismatchException;

public class MatrixMultiplication {
    public static double[][] multiplyMatrices(double[][] A, double[][] B) {
        int n = A.length;
        double[][] C = new double[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                C[i][j] = 0.0;
                for (int k = 0; k < n; k++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }
        return C;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = 0;
        double[][] A = null;
        double[][] B = null;

        // Get matrix size with validation
        while (true) {
            System.out.print("Enter matrix size (n, positive integer): ");
            try {
                String input = scanner.nextLine();
                n = Integer.parseInt(input);
                if (n <= 0) {
                    System.out.println("Error: Size must be positive. Try entering a positive number.");
                    continue;
                }
                A = new double[n][n];
                B = new double[n][n];
                break;
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid positive integer.");
            }
        }

        // Get matrix A with validation
        System.out.println("Enter matrix A (row-wise, one element per line):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                while (true) {
                    System.out.printf("A[%d][%d]: ", i, j);
                    try {
                        String input = scanner.nextLine();
                        A[i][j] = Double.parseDouble(input);
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Please enter a valid number (negative and decimal values allowed).");
                    }
                }
            }
        }

        // Get matrix B with validation
        System.out.println("Enter matrix B (row-wise, one element per line):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                while (true) {
                    System.out.printf("B[%d][%d]: ", i, j);
                    try {
                        String input = scanner.nextLine();
                        B[i][j] = Double.parseDouble(input);
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Please enter a valid number (negative and decimal values allowed).");
                    }
                }
            }
        }

        double[][] C = multiplyMatrices(A, B);

        System.out.println("\nResultant matrix C:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%.2f\t", C[i][j]);
            }
            System.out.println();
        }

        scanner.close();
    }
}
/*
All cases always perform full multiplication Θ(n³). Must execute all three nested loop
 */