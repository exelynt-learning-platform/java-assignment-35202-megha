
import java.util.Scanner;

public class TryCatchFinallyDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        // try block: Contains code that may cause an exception.
        try {
            int result = num1 / num2;
            System.out.println("Division Result: " + result);
        }

        // catch block: Handles ArithmeticException when dividing by zero.
        catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        }

        // finally block: Always executes, whether an exception occurs or not.
        finally {
            System.out.println("Operation completed");
        }

        sc.close();
    }
}
