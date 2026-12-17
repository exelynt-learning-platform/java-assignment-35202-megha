
import java.util.Scanner;
import java.util.InputMismatchException;

public class MultipleCatchDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // Accept array size from the user.
            System.out.print("Enter array size: ");
            int size = sc.nextInt();

            int[] numbers = new int[size];

            // Accept array elements.
            System.out.println("Enter " + size + " integer elements:");

            for (int i = 0; i < size; i++) {
                numbers[i] = sc.nextInt();
            }

            // Ask the user for an index.
            System.out.print("Enter index to access: ");
            int index = sc.nextInt();

            // Multiple catch blocks handle different exceptions.
            try {
                System.out.println("Element at index " + index
                        + " is: " + numbers[index]);
            }

            // Handles invalid array index.
            catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Error: Invalid index! Please enter a valid array index.");
            }

            // Nested try-catch handles unexpected NullPointerException.
            try {
                String message = null;
                System.out.println(message.length());
            }

            catch (NullPointerException e) {
                System.out.println("Error: Null value encountered. Cannot access its methods.");
            }

        }

        // Handles invalid input type.
        catch (InputMismatchException e) {
            System.out.println("Error: Please enter integer values only.");
        }

        // Handles other unexpected exceptions.
        catch (NegativeArraySizeException e) {
            System.out.println("Error: Array size cannot be negative.");
        }

        // Finally executes regardless of exceptions.
        finally {
            System.out.println("Program execution completed.");
            sc.close();
        }
    }
}
