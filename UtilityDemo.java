
import java.util.Scanner;
import java.util.Random;

public class UtilityDemo {

    // Constants
    static final int STUDENTS = 3;
    static final int MIN_BONUS = 1;
    static final int MAX_BONUS = 10;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int[] marks = new int[STUDENTS];
        int[] bonus = new int[STUDENTS];
        int[] finalMarks = new int[STUDENTS];

        // Accept marks using Scanner with validation
        for (int i = 0; i < STUDENTS; i++) {

            System.out.print("Enter marks for student " + (i + 1) + ": ");

            while (true) {

                if (sc.hasNextInt()) {
                    marks[i] = sc.nextInt();

                    if (marks[i] >= 0 && marks[i] <= 100) {
                        break;
                    } else {
                        System.out.print("Enter marks between 0 and 100: ");
                    }

                } else {
                    System.out.print("Invalid input! Enter a number: ");
                    sc.next();
                }
            }
        }

        // Generate bonus marks and calculate final marks
        for (int i = 0; i < STUDENTS; i++) {

            // Random generates bonus marks between 1 and 10
            bonus[i] = random.nextInt(MAX_BONUS) + MIN_BONUS;

            finalMarks[i] = marks[i] + bonus[i];
        }

        // Find highest and lowest marks using Math class
        int highest = finalMarks[0];
        int lowest = finalMarks[0];
        int total = 0;

        for (int i = 0; i < STUDENTS; i++) {

            highest = Math.max(highest, finalMarks[i]);
            lowest = Math.min(lowest, finalMarks[i]);

            total = total + finalMarks[i];
        }

        // Calculate average marks
        double average = (double) total / STUDENTS;

        // Display results
        System.out.println("\n----- Student Results -----");

        for (int i = 0; i < STUDENTS; i++) {

            System.out.println("\nStudent " + (i + 1));
            System.out.println("Original Marks: " + marks[i]);
            System.out.println("Bonus Marks: " + bonus[i]);
            System.out.println("Final Marks: " + finalMarks[i]);
        }

        System.out.println("\nHighest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);
        System.out.println("Average Marks: " + average);

        sc.close();
    }
}
