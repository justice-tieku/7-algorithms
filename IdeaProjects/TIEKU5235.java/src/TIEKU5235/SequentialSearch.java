package TIEKU5235;

/*
            EXAMPLE 1
          ALGORITHM
    SequentialSearch(A[0..n-1], K)
    Searches for value K in array A
    Input: Array A and search key K
    Output: Index of K in A or -1 if not found
    i ← 0
     while i < n and A[i] ≠ K do
        i ← i + 1
    if i < n
        return i
    else
        return -1

        PSEUDO CODE :
  SequentialSearch(A[0..n-1], K)
    Searches for value K in array A
    Input: Array A and search key K
    Output: Index of K in A or -1 if not found
    i ← 0
     while i < n and A[i] ≠ K do
        i ← i + 1
    if i < n
        return i
    else
        return -1


        FLOW CHAT:
 START
  |
  v
[Initialize i = 0]
  |
  v
[Is i < n AND A[i] ≠ K?] ---No---> [Is i < n?] ---Yes---> [Return i]
  | Yes                                  | No
  v                v
[Increment i]                     [Return -1]
  |
  v
[Repeat]

 */
import java.util.Scanner;

public class SequentialSearch {
    public static int sequentialSearch(int[] array, int key) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == key) {
                return i; // Return index if found
            }
        }
        return -1; // Return -1 if not found
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = 0;
        int[] array = null;

        // Get array size with validation
        while (true) {
            System.out.print("Enter the size of the array (Only positive numbers):  ");
            try {
                size = Integer.parseInt(scanner.nextLine());
                if (size <= 0) {
                    System.out.println("Error: Size must be positive. Try again by entering a positive digit");
                    continue;
                }
                array = new int[size];
                break;
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
            }
        }

        // Get array elements with validation
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < size; i++) {
            while (true) {
                System.out.print("Element " + (i + 1) + ": ");
                try {
                    array[i] = Integer.parseInt(scanner.nextLine());
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Error: Please enter a valid integer (negative numbers allowed).");
                }
            }
        }

        // Get search key with validation
        int key = 0;
        while (true) {
            System.out.print("Enter the value to search for in the array: ");
            try {
                key = Integer.parseInt(scanner.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid integer (negative numbers allowed).");
            }
        }

        // Perform search
        int result = sequentialSearch(array, key);

        // Display result
        if (result == -1) {
            System.out.println("Value not found in the array.");
        } else {
            System.out.println("Value found at index: " + result);
        }

        scanner.close();
    }
}

/*
        GRAPH OF ANALYSIS:
  Number of Comparisons
   ^
   | Worst Case (n)
   |    *
   |   /
   |  /
   | /
   |/____ Average Case (n/2)
   |     *
   |    /
   |   /
   |  /
   | /
   |/_____ Best Case (1)
   +--------------------------> Array Size (n)
   CASES :
   1. The best case:O(1)-The element is found at the first position
   2.Worst case:O(n)-The element is at the last position or not present.
   3. The average case:O(n)- On average we need to check half the elements(n/2 comparisons)
 */



