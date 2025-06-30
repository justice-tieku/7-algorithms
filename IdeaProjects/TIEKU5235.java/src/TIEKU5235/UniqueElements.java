package TIEKU5235;/*
 EXAMPLE 3

 Algorithm:
 Determine if all element in the array are distinct
 Input: Array A[0..n-1]
Output: Boolean (true if all unique, false if duplicates exist)
Method: Compare each  element with each other element using rested loop

        PSEUDO CODE
  ALGORITHM TIEKU5235.UniqueElements(A[0..n-1])
    for i ← 0 to n-2 do
        for j ← i+1 to n-1 do
            if A[i] = A[j]
                return false
    return true

            FLOWCHAT
    START
  │
  ▼
[Initialize i = 0]
  │
  ▼
┌─────────────────────┐
│   Is i < n-1?       │◄───┐
└─────────┬───────────┘    │
  │ Yes   │ No             │
  ▼       ▼                │
[Initialize j = i+1]    [Return true]
  │                       │
  ▼                       │
┌─────────────────────┐   │
│   Is j < n?         │   │
└─────────┬───────────┘   │
  │ Yes   │ No            │
  ▼       ▼               │
┌─────────────────────┐  │
│   Is A[i] = A[j]?   │  │
└─────────┬───────────┘  │
  │ Yes   │ No           │
  ▼       ▼              │
[Return false]     [j++]─┘
  │                    │
  ▼                    │
END                 ───┘
 */

import java.util.Scanner;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;

public class UniqueElements {
    public static void analyzeElements(int[] A) {
        HashMap<Integer, Integer> frequencyMap = new HashMap<>();
        List<Integer> uniqueElements = new ArrayList<>();
        List<Integer> duplicateElements = new ArrayList<>();

        // Count frequency of each element
        for (int num : A) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        // Categorize elements
        for (int num : A) {
            if (frequencyMap.get(num) == 1) {
                if (!uniqueElements.contains(num)) {
                    uniqueElements.add(num);
                }
            } else {
                if (!duplicateElements.contains(num)) {
                    duplicateElements.add(num);
                }
            }
        }

        // Display results
        System.out.println("\nAnalysis Results:");
        System.out.println("Unique elements: " + uniqueElements);
        System.out.println("Duplicate elements: " + duplicateElements);

        if (duplicateElements.isEmpty()) {
            System.out.println("All elements are unique!");
        } else {
            System.out.println("Not all elements are unique.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = 0;
        int[] array = null;

        // Get array size with validation
        while (true) {
            System.out.print("Enter array size (positive integer): ");
            try {
                String input = scanner.nextLine();
                n = Integer.parseInt(input);
                if (n <= 0) {
                    System.out.println("Error: Size must be positive. Try again.");
                    continue;
                }
                array = new int[n];
                break;
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid positive integer.");
            }
        }

        // Get array elements with validation
        System.out.println("Enter array elements (one per line):");
        for (int i = 0; i < n; i++) {
            while (true) {
                System.out.print("Element " + (i + 1) + ": ");
                try {
                    String input = scanner.nextLine();
                    array[i] = Integer.parseInt(input);
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Error: Please enter a valid integer (negative numbers allowed).");
                }
            }
        }

        analyzeElements(array);
        scanner.close();
    }
}
/*
The time complexity graph of the code is shown below
Time Complexity Growth (n vs operations)

Operations (n²)
  ↑
  │* * * * * * * * * * *  ← Worst/Average Case (O(n²))
  │*
  │ *
  │  *
  │   *
  │    *
  │     * ← Best Case (O(1))
  └───────────→
      Array Size (n)

      Best case scenario: First two element are duplicates O(1). Returns immediately
      Worst case scenario:All element unique O(n^2).Must check all possible pairs
      Average case:Duplicates exist in middle O(n^2). Typically requires n^2/4 checks
       */