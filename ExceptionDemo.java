
import java.io.IOException;

public class ExceptionDemo {

    public static void main(String[] args) {

        // 1. Checked Exception Demonstration
        // Checked exceptions are checked by the compiler.
        // IOException is a checked exception.
        // It occurs when an input/output operation fails.

        try {
            throw new IOException("File could not be accessed.");
        }
        catch (IOException e) {
            System.out.println("Checked Exception Caught: " + e.getMessage());
        }

        // 2. Unchecked Exception Demonstration
        // Unchecked exceptions occur at runtime.
        // They are not checked by the compiler.
        // ArithmeticException occurs because we divide by zero.

        try {
            int a = 10;
            int b = 0;

            int result = a / b;

            System.out.println("Result: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Unchecked Exception Caught: Division by zero is not allowed.");
        }

        // Program continues after handling both exceptions.
        System.out.println("Program executed successfully!");
    }
}
