
import java.util.Scanner;
import java.util.Random;
import java.util.InputMismatchException;

// Custom exception for invalid marks
class InvalidMarksException extends Exception {

    public InvalidMarksException(String message) {
        super(message);
    }
}

public class StudentGrades {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int[] finalMarks = new int[3];
        String[] names = new String[3];

        try {

            // Accept details of three students
            for (int i = 0; i < 3; i++) {

                System.out.print("\nEnter student name: ");
                String name = sc.nextLine();

                // Remove extra spaces and convert to lowercase
                name = name.trim().toLowerCase();

                // Capitalize first letter of each word
                String[] words = name.split(" ");
                String formattedName = "";

                for (String word : words) {
                    if (word.length() > 0) {
                        formattedName = formattedName +
                                word.substring(0, 1).toUpperCase() +
                                word.substring(1) + " ";
                    }
                }

                names[i] = formattedName.trim();

                boolean valid = false;
                int marks = 0;

                // Accept and validate marks
                while (!valid) {

                    try {

                        System.out.print("Enter marks: ");

                        int input = sc.nextInt();
                        sc.nextLine();

                        // Convert String into Integer and Double
                        String marksText = String.valueOf(input);

                        Integer marksObject = Integer.parseInt(marksText);
                        Double doubleMarks = Double.parseDouble(marksText);

                        // Autoboxing: primitive to wrapper object
                        Integer box = input;

                        // Unboxing: wrapper object to primitive
                        int value = box;

                        marks = value;

                        // Throw custom exception for invalid marks
                        if (marks < 0 || marks > 100) {
                            throw new InvalidMarksException(
                                    "Marks must be between 0 and 100.");
                        }

                        valid = true;

                    }
                    catch (InputMismatchException e) {
                        System.out.println("Please enter numbers only.");
                        sc.nextLine();
                    }
                    catch (NumberFormatException e) {
                        System.out.println("Invalid number format.");
                    }
                    catch (InvalidMarksException e) {
                        System.out.println(e.getMessage());
                    }
                    finally {
                        System.out.println("Marks validation completed.");
                    }
                }

                // Generate random bonus marks between 1 and 10
                int bonus = random.nextInt(10) + 1;

                // Calculate final marks using Math class
                finalMarks[i] = Math.min(100, marks + bonus);

                System.out.println("Bonus Marks: " + bonus);
                System.out.println("Final Marks: " + finalMarks[i]);
            }

            // Calculate highest, lowest and average marks
            int highest = finalMarks[0];
            int lowest = finalMarks[0];
            int total = 0;

            for (int i = 0; i < 3; i++) {

                highest = Math.max(highest, finalMarks[i]);
                lowest = Math.min(lowest, finalMarks[i]);

                total = total + finalMarks[i];
            }

            double average = total / 3.0;

            // Display final student results
            System.out.println("\n===== STUDENT GRADE REPORT =====");

            for (int i = 0; i < 3; i++) {
                System.out.println(names[i] + " : " + finalMarks[i]);
            }

            System.out.println("\nHighest Marks: " + highest);
            System.out.println("Lowest Marks: " + lowest);
            System.out.println("Average Marks: " + average);

        }
        finally {

            // Finally block always executes
            System.out.println("\nProgram execution completed.");
            sc.close();
        }
    }
}
