import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/**
 * College Canteen Menu Tracker (CS 1102 Unit 3 Assignment).
 * Demonstrates exception handling (try-catch-finally), 1D and 2D array
 * manipulation with bounds checking, linear search, and bubble sort.
 */
public class MenuTracker {

    private static final String JDK_PROMPT = "Input attempt finished.";
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== College Canteen Menu Tracker ===");

        // ============================================================
        // Q1: Day 1 Price Recording with Exception Handling
        // ============================================================
        int n = readPositiveInt(scanner, "Enter the number of canteen items (n): ");
        int[] day1Prices = new int[n];

        System.out.println("\nEnter " + n + " integer prices for Day 1:");
        for (int i = 0; i < n; i++) {
            boolean valid = false;
            while (!valid) {
                try {
                    System.out.print("Price for item " + i + ": ");
                    int price = Integer.parseInt(scanner.nextLine().trim());
                    if (price < 0) {
                        throw new IllegalArgumentException("Price cannot be negative.");
                    }
                    day1Prices[i] = price;
                    valid = true;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input: Please enter a valid integer price.");
                } catch (IllegalArgumentException e) {
                    System.out.println("Invalid input: " + e.getMessage());
                } finally {
                    System.out.println(JDK_PROMPT);
                }
            }
        }

        System.out.println("\nDay 1 Price List: " + Arrays.toString(day1Prices));

        // ============================================================
        // Q2: Day 1 Statistics, 2D Array (pricesByDay), and DayOne Copy
        // ============================================================
        System.out.println("\n--- Q2: Day 1 Statistics & 2D Price Table ---");
        int min = day1Prices[0];
        int max = day1Prices[0];
        int sum = 0;

        for (int price : day1Prices) {
            if (price < min) {
                min = price;
            }
            if (price > max) {
                max = price;
            }
            sum += price;
        }
        double average = (double) sum / day1Prices.length;

        System.out.println("Minimum = " + min);
        System.out.println("Maximum = " + max);
        System.out.printf("Average = %.2f%n", average);

        // Create 3 x n 2D array (Day 1 = row 0, Day 2 = row 1, Day 3 = row 2)
        int[][] pricesByDay = new int[3][n];
        for (int col = 0; col < n; col++) {
            pricesByDay[0][col] = day1Prices[col];
        }

        System.out.println("\nInitial pricesByDay Table (3 days x " + n + " items):");
        print2DTable(pricesByDay);

        // Update cell(s) in pricesByDay with full bounds checking
        boolean keepUpdating = true;
        while (keepUpdating) {
            System.out.print("\nWould you like to update a cell in pricesByDay? (yes/no): ");
            String choice = scanner.nextLine().trim().toLowerCase();
            if (!choice.equals("yes") && !choice.equals("y")) {
                keepUpdating = false;
                continue;
            }

            try {
                System.out.print("Enter day index (0 for Day 1, 1 for Day 2, 2 for Day 3): ");
                int dayIndex = Integer.parseInt(scanner.nextLine().trim());
                if (dayIndex < 0 || dayIndex >= pricesByDay.length) {
                    throw new ArrayIndexOutOfBoundsException(
                        "Day index must be between 0 and " + (pricesByDay.length - 1) + "."
                    );
                }

                System.out.print("Enter item index (0 to " + (n - 1) + "): ");
                int itemIndex = Integer.parseInt(scanner.nextLine().trim());
                if (itemIndex < 0 || itemIndex >= n) {
                    throw new ArrayIndexOutOfBoundsException(
                        "Item index must be between 0 and " + (n - 1) + "."
                    );
                }

                System.out.print("Enter new integer price: ");
                int newPrice = Integer.parseInt(scanner.nextLine().trim());
                if (newPrice < 0) {
                    throw new IllegalArgumentException("Price cannot be negative.");
                }

                pricesByDay[dayIndex][itemIndex] = newPrice;
                System.out.println("Updated pricesByDay[" + dayIndex + "][" + itemIndex + "] = " + newPrice);
            } catch (NumberFormatException e) {
                System.out.println("Update error: Please enter valid integer values.");
            } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e) {
                System.out.println("Update error: " + e.getMessage());
            }
        }

        System.out.println("\nUpdated pricesByDay Table:");
        print2DTable(pricesByDay);

        // Copy first row of pricesByDay into separate 1D array named DayOne
        int[] DayOne = Arrays.copyOf(pricesByDay[0], pricesByDay[0].length);
        System.out.println("\nCopied 1D array DayOne: " + Arrays.toString(DayOne));

        // ============================================================
        // Q3: Linear Search and Bubble Sort on DayOne
        // ============================================================
        System.out.println("\n--- Q3: Linear Search & Bubble Sort on DayOne ---");
        int target = readNonNegativeInt(scanner, "Enter a price to search for in DayOne: ");
        List<Integer> foundIndices = linearSearchAll(DayOne, target);

        if (foundIndices.isEmpty()) {
            System.out.println("Linear Search Result: Price " + target + " not found.");
        } else {
            System.out.println("Linear Search Result: Price " + target + " found at index/indices: " + foundIndices);
        }

        int swapCount = bubbleSort(DayOne);
        System.out.println("Sorted DayOne (Ascending): " + Arrays.toString(DayOne));
        System.out.println("Total swaps performed = " + swapCount);

        scanner.close();
    }

    /**
     * Reads a strictly positive integer using try-catch-finally validation.
     */
    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value <= 0) {
                    throw new IllegalArgumentException("Number of items must be greater than 0.");
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input: Please enter a valid integer.");
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid input: " + e.getMessage());
            } finally {
                System.out.println(JDK_PROMPT);
            }
        }
    }

    /**
     * Reads a non-negative integer for search queries.
     */
    private static int readNonNegativeInt(Scanner scanner, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value < 0) {
                    throw new IllegalArgumentException("Price cannot be negative.");
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input: Please enter a valid integer.");
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid input: " + e.getMessage());
            }
        }
    }

    /**
     * Prints the 2D pricesByDay table in a readable row-and-column format.
     */
    private static void print2DTable(int[][] table) {
        for (int day = 0; day < table.length; day++) {
            System.out.print("Day " + (day + 1) + " (row " + day + "): ");
            for (int item = 0; item < table[day].length; item++) {
                System.out.printf("%5d", table[day][item]);
            }
            System.out.println();
        }
    }

    /**
     * Performs linear search on an array and returns all matching indices.
     */
    private static List<Integer> linearSearchAll(int[] array, int target) {
        List<Integer> indices = new ArrayList<>();
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                indices.add(i);
            }
        }
        return indices;
    }

    /**
     * Sorts an array in ascending order using optimized bubble sort
     * and returns the total number of swaps performed.
     */
    private static int bubbleSort(int[] array) {
        int swaps = 0;
        boolean swappedSomething = true;

        while (swappedSomething) {
            swappedSomething = false;
            for (int i = 0; i < array.length - 1; i++) {
                if (array[i] > array[i + 1]) {
                    int temp = array[i];
                    array[i] = array[i + 1];
                    array[i + 1] = temp;
                    swaps++;
                    swappedSomething = true;
                }
            }
        }
        return swaps;
    }
}
