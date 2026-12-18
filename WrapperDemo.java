
import java.util.Scanner;

public class WrapperDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Accept marks as String input
        System.out.print("Enter first subject marks: ");
        String s1 = sc.nextLine();

        System.out.print("Enter second subject marks: ");
        String s2 = sc.nextLine();

        System.out.print("Enter third subject marks: ");
        String s3 = sc.nextLine();

        // Convert String into Integer using wrapper class
        Integer m1 = Integer.parseInt(s1);
        Integer m2 = Integer.parseInt(s2);
        Integer m3 = Integer.parseInt(s3);

        // Autoboxing: converting primitive int into Integer object
        int marks = 80;
        Integer obj = marks;

        // Unboxing: converting Integer object into primitive int
        int value = obj;

        // Calculate average using Double wrapper class
        Double average = (m1 + m2 + m3) / 3.0;

        // Display results
        System.out.println("First Marks: " + m1);
        System.out.println("Second Marks: " + m2);
        System.out.println("Third Marks: " + m3);

        System.out.println("Autoboxing Value: " + obj);
        System.out.println("Unboxing Value: " + value);

        System.out.println("Average Marks: " + average);

        sc.close();
    }
}
