package snipes;
import java.util.Scanner;

public class menu {
    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    /** 
     * @param args
     */
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        clearScreen();
        System.out.println("=== Projekt HRS: Simple Console Prompt UI ===");

        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Say hello");
            System.out.println("2. Compute factorial-like sum (FactorialMemoization)");
            System.out.println("3. Exit");
            System.out.print("Enter choice (1-3): ");

            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                clearScreen();
                System.out.print("Enter your name: ");
                String name = scanner.nextLine().trim();
                if (name.isEmpty()) {
                    name = "Guest";
                }
                System.out.println("Hello, " + name + "!");

            } else if (choice.equals("2")) {
                clearScreen();
                System.out.print("Enter a non-negative integer: ");
                String input = scanner.nextLine().trim();
                try {
                    int n = Integer.parseInt(input);
                    if (n < 0) {
                        System.out.println("Please enter a non-negative integer.");
                        continue;
                    }
                    long result = FactorialMemoization.factorial(n);
                    System.out.println("Result for n=" + n + " is " + result);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid integer input: " + input);
                }

            } else if (choice.equals("3")) {
                clearScreen();
                System.out.println("Goodbye!");
                break;

            } else {
                System.out.println("Invalid choice. Please select 1, 2, or 3.");
            }
        }

        scanner.close();
    }
}