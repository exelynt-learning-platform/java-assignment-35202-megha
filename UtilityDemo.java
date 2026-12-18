
import java.util.Scanner;
import java.util.Random;

public class UtilityDemo {

    public static void main(String[] args) {

        // Scanner is used to accept user input
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first student marks: ");
        int marks1 = sc.nextInt();

        System.out.print("Enter second student marks: ");
        int marks2 = sc.nextInt();

        System.out.print("Enter third student marks: ");
        int marks3 = sc.nextInt();

        // Random class generates bonus marks between 1 and 10
        Random random = new Random();

        int bonus1 = random.nextInt(10) + 1;
        int bonus2 = random.nextInt(10) + 1;
        int bonus3 = random.nextInt(10) + 1;

        // Add bonus marks to original marks
        int final1 = marks1 + bonus1;
        int final2 = marks2 + bonus2;
        int final3 = marks3 + bonus3;

        // Math class is used to calculate highest and lowest marks
        int highest = Math.max(final1, Math.max(final2, final3));
        int lowest = Math.min(final1, Math.min(final2, final3));

        // Calculate average marks
        double average = (final1 + final2 + final3) / 3.0;

        // Display results
        System.out.println("\n----- Student Results -----");

        System.out.println("Student 1 Original Marks: " + marks1);
        System.out.println("Student 1 Bonus Marks: " + bonus1);
        System.out.println("Student 1 Final Marks: " + final1);

        System.out.println("\nStudent 2 Original Marks: " + marks2);
        System.out.println("Student 2 Bonus Marks: " + bonus2);
        System.out.println("Student 2 Final Marks: " + final2);

        System.out.println("\nStudent 3 Original Marks: " + marks3);
        System.out.println("Student 3 Bonus Marks: " + bonus3);
        System.out.println("Student 3 Final Marks: " + final3);

        System.out.println("\nHighest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);
        System.out.println("Average Marks: " + average);

        sc.close();
    }
}
