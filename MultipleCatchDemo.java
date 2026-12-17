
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

            System.out.print("Enter index to access: ");
            int index = sc.nextInt();

            // Outer try handles array access.
            try {
                System.out.println("Element at index " + index
                        + " is: " + numbers[index]);

                // Nested try-catch handles NullPointerException.
                // User input determines whether the value is null.
                System.out.print("Enter a word (type null to test): ");
                String input = sc.next();

                String message = input.equalsIgnoreCase("null")
                        ? null : input;

                try {
                    System.out.println("Word length: " + message.length());
                }

                catch (NullPointerException e) {
                    System.out.println(
                            "Error: Cannot access methods on a null value.");
                }
            }

            // Handles invalid array index.
            catch (ArrayIndexOutOfBoundsException e) {
                System.out.println(
                        "Error: Please enter a valid array index.");
            }

        }

        // Handles invalid integer input.
        catch (InputMismatchException e) {
            System.out.println(
                    "Error: Please enter integer values only.");
        }

        // Handles negative array size.
        catch (NegativeArraySizeException e) {
            System.out.println(
                    "Error: Array size cannot be negative.");
        }

        finally {
            System.out.println("Program execution completed.");
            sc.close();
        }
    }
}
