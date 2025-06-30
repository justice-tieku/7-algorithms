package TIEKU5235;
/*
EXAMPLE 6
ALGORITHM:
Algorithm GaussianElimination(A[0..n-1, 0..n])
// Transforms an n×(n+1) augmented matrix into row echelon form
// Input: A - Augmented matrix representing a system of linear equations
// Output: Modified matrix A in upper triangular form

for i ← 0 to n-2 do               // Pivot row
    for j ← i+1 to n-1 do         // Rows below the pivot
        factor ← A[j,i] / A[i,i]  // Compute elimination factor
        for k ← i to n do         // Columns to update
            A[j,k] ← A[j,k] - A[i,k] * factor

            PSEUDO CODE :
   ALGORITHM GaussianElimination(A[0..n-1, 0..n])
    // Input: n×(n+1) augmented matrix A representing system of equations
    // Output: Matrix in row echelon form
    for i ← 0 to n-2 do
        for j ← i+1 to n-1 do
            factor ← A[j,i] / A[i,i]
            for k ← i to n do
                A[j,k] ← A[j,k] - A[i,k] * factor

                FLOW CHAT:
 START
  |
  v
[Initialize i = 0]
  |
  v
[Is i < n-1?] --No--> [END]
  | Yes
  v
[Initialize j = i+1]
  |
  v
[Is j < n?] --No--> [i ← i+1]
  | Yes
  v
[Initialize k = i]
  |
  v
[Is k ≤ n?] --No--> [j ← j+1]
  | Yes
  v
[A[j,k] ← A[j,k] - A[i,k]*A[j,i]/A[i,i]]
  |
  v
[k ← k+1]
  |
  v
[Repeat k loop]
 */
import java.util.Scanner;
import java.util.InputMismatchException;

public class GaussianElimination {
    public static void gaussianElimination(double[][] A) {
        int n = A.length;

        for (int i = 0; i < n-1; i++) {
            // Partial pivoting would improve numerical stability
            for (int j = i+1; j < n; j++) {
                double factor = A[j][i] / A[i][i];
                for (int k = i; k <= n; k++) {
                    A[j][k] -= A[i][k] * factor;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = 0;
        double[][] A = null;

        // Get number of equations with validation
        while (true) {
            System.out.print("Enter number of equations: ");
            try {
                n = Integer.parseInt(scanner.nextLine());
                if (n <= 0) {
                    System.out.println("Error: Number must be positive. Try again.");
                    continue;
                }
                A = new double[n][n+1];
                break;
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid positive integer.");
            }
        }

        // Get matrix coefficients with validation
        System.out.println("Enter augmented matrix coefficients (row-wise):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= n; j++) {
                while (true) {
                    System.out.printf("Enter A[%d][%d]: ", i, j);
                    try {
                        A[i][j] = Double.parseDouble(scanner.nextLine());
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Please enter a valid number (negative and decimal values allowed).");
                    }
                }
            }
        }

        gaussianElimination(A);

        System.out.println("\nMatrix after Gaussian elimination:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= n; j++) {
                System.out.printf("%.2f\t", A[i][j]);
            }
            System.out.println();
        }

        scanner.close();
    }
}

/*
GRAPH OF ANALYSIS:
Number of Operations
   ^
   |
   |  Worst/Average Case (n³)
   |       *
   |      /
   |     /
   |    /
   |   /
   |  /
   | /
   |/_______ Best Case (n³)
   +--------------------------> Matrix Size (n)

   CASES :
 1. Best case:O(n³) - Even for already triangular matrices
 2. Worst Case: O(n³) - Dense matrices requiring full elimination
 3. Average Case: O(n³) - Typical case for random matrices

 */
