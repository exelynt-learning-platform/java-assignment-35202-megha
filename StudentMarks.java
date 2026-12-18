import java.util.Scanner;

public class StudentMarks {

    // throws declares the exception
    public static void checkMarks(int marks) throws InvalidMarksException {

        // throw is used to throw an exception
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Invalid marks! Enter marks between 0 and 100.");
        }

        System.out.println("Valid Marks: " + marks);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks: ");
        int marks = sc.nextInt();

        try {
            checkMarks(marks);
        }
        catch (InvalidMarksException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}