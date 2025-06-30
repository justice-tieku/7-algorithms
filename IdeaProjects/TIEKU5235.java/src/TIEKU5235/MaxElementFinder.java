/*
ALGORITHM
    Start

    Display input method options (manual entry or file upload)

    Get user choice

        If invalid choice, show error and repeat

    Based on choice:

        Manual Input:

            Get count of numbers

            For each number:

                Validate input is numeric

                Add to list if valid

        File Input:

            Get file path

            Read file line by line

            Skip invalid numbers (non-numeric)

            Add valid numbers to list

    Find maximum number in the list

    Display result (or error if no valid numbers)
    End
                PSEUDO CODE
    BEGIN
  choice = GET "Input method? (1=Manual, 2=File)"
  numbers = (choice == 1) ? MANUAL_INPUT() : FILE_INPUT()
  IF numbers NOT EMPTY: PRINT "Max: " + MAX(numbers)
  ELSE: PRINT "Error: No numbers"
END
 */

import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

public class MaxElementFinder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] numbers;

        while (true) {
            System.out.println("\nChoose input method:");
            System.out.println("1. Enter numbers manually");
            System.out.println("2. Upload numbers from a file");
            System.out.print("Your choice (1 or 2): ");

            String choiceInput = scanner.nextLine();

            try {
                int choice = Integer.parseInt(choiceInput);

                if (choice == 1) {
                    numbers = getManualInput(scanner);
                    break;
                } else if (choice == 2) {
                    numbers = getFileInput(scanner);
                    break;
                } else {
                    System.out.println("❗ Please enter 1 or 2 only.");
                }
            } catch (NumberFormatException e) {
                System.out.println("❗ Invalid choice. Please enter 1 or 2.");
            }
        }

        if (numbers.length > 0) {
            double max = findMax(numbers);
            System.out.println("\n✅ The largest element is: " + max);
        } else {
            System.out.println("\n❌ No valid numbers were provided.");
        }

        scanner.close();
    }

    private static double[] getManualInput(Scanner scanner) {
        ArrayList<Double> numbers = new ArrayList<>();

        System.out.print("\nHow many numbers?:  ");
        while (true) {
            try {
                int count = Integer.parseInt(scanner.nextLine());
                System.out.println("Enter " + count + " numbers:");

                for (int i = 0; i < count; i++) {
                    while (true) {
                        System.out.print("Number " + (i+1) + ": ");
                        String input = scanner.nextLine();
                        try {
                            double num = Double.parseDouble(input);
                            numbers.add(num);
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("❗ The element entered is invalid. Only numbers are allowed .");
                        }
                    }
                }
                break;
            } catch (NumberFormatException e) {
                System.out.print("❗ Invalid count. How many numbers? ");
            }
        }

        return listToArray(numbers);
    }

    private static double[] getFileInput(Scanner scanner) {
        ArrayList<Double> numbers = new ArrayList<>();

        while (true) {
            System.out.print("\nEnter file path: ");
            String path = scanner.nextLine();

            try (Scanner fileScanner = new Scanner(new File(path))) {
                while (fileScanner.hasNextLine()) {
                    String line = fileScanner.nextLine().trim();
                    if (!line.isEmpty()) {
                        try {
                            numbers.add(Double.parseDouble(line));
                        } catch (NumberFormatException e) {
                            System.out.println(" Skipping invalid number: " + line);
                        }
                    }
                }

                if (numbers.isEmpty()) {
                    System.out.println("❗ No valid numbers found in file. Try another file.");
                } else {
                    break;
                }
            } catch (FileNotFoundException e) {
                System.out.println("❗ File not found. Please check the path.");
            }
        }

        return listToArray(numbers);
    }

    private static double[] listToArray(List<Double> list) {
        double[] array = new double[list.size()];
        for (int i = 0; i < array.length; i++) {
            array[i] = list.get(i);
        }
        return array;
    }

    private static double findMax(double[] array) {
        double max = array[0];
        for (double num : array) {
            if (num > max) max = num;
        }
        return max;
    }
}