
import java.util.Scanner;
import java.util.Random;
import java.util.InputMismatchException;

public class StudentGrades {

    static final int MAX_MARKS = 100;
    static final int BONUS_MAX = 10;
    static final int DEFAULT_STUDENTS = 3;

    // Method to validate marks
    public static void validateMarks(int marks)
            throws InvalidMarksException {

        if (marks < 0 || marks > MAX_MARKS) {
            throw new InvalidMarksException(
                    "Marks must be between 0 and 100.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String[] names = new String[DEFAULT_STUDENTS];
        int[] finalMarks = new int[DEFAULT_STUDENTS];

        try {

            for (int i = 0; i < DEFAULT_STUDENTS; i++) {

                System.out.print("\nEnter student name: ");
                String name = sc.nextLine().trim().toLowerCase();

                // Format student name
                String[] words = name.split("\\s+");
                String formattedName = "";

                for (String word : words) {
                    if (word.length() > 0) {
                        formattedName += word.substring(0, 1).toUpperCase()
                                + word.substring(1) + " ";
                    }
                }

                names[i] = formattedName.trim();

                boolean valid = false;

                while (!valid) {

                    try {

                        System.out.print("Enter marks: ");

                        // Read marks as String
                        String marksText = sc.nextLine();

                        // Convert String into Integer
                        int marks = Integer.parseInt(marksText);

                        // Validate marks using custom exception
                        validateMarks(marks);

                        // Autoboxing
                        Integer boxedMarks = marks;

                        // Unboxing
                        int originalMarks = boxedMarks;

                        // Generate bonus marks
                        int bonus = random.nextInt(BONUS_MAX) + 1;

                        // Add bonus without exceeding maximum marks
                        finalMarks[i] = Math.min(
                                MAX_MARKS, originalMarks + bonus);

                        System.out.println("Bonus Marks: " + bonus);
                        System.out.println("Final Marks: " + finalMarks[i]);

                        valid = true;

                    }
                    catch (NumberFormatException e) {
                        System.out.println("Please enter numbers only.");
                    }
                    catch (InvalidMarksException e) {
                        System.out.println(e.getMessage());
                    }
                    finally {
                        System.out.println("Marks checking completed.");
                    }
                }
            }

            // Calculate highest, lowest and total marks
            int highest = finalMarks[0];
            int lowest = finalMarks[0];
            int total = 0;

            for (int i = 0; i < DEFAULT_STUDENTS; i++) {

                highest = Math.max(highest, finalMarks[i]);
                lowest = Math.min(lowest, finalMarks[i]);

                total += finalMarks[i];
            }

            // Calculate average using Double wrapper class
            String averageText = String.valueOf(
                    total / (double) DEFAULT_STUDENTS);

            Double average = Double.parseDouble(averageText);

            // Display student report
            System.out.println("\n===== STUDENT GRADE REPORT =====");

            for (int i = 0; i < DEFAULT_STUDENTS; i++) {
                System.out.println(names[i] + " : " + finalMarks[i]);
            }

            System.out.println("\nHighest Marks: " + highest);
            System.out.println("Lowest Marks: " + lowest);
            System.out.println("Average Marks: " + average);

        }
        catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter a number.");
        }
        finally {
            // Finally block always executes
            System.out.println("\nProgram execution completed.");
            sc.close();
        }
    }
}
