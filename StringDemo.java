
import java.util.Scanner;

public class StringDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Accept student name
        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        // Remove extra spaces from beginning and end
        name = name.trim();

        // Replace special characters with empty space
        name = name.replace("@", "").replace("#", "");

        // Check whether name is empty
        if (name.length() == 0) {
            System.out.println("Please enter a valid name.");
        }
        else {

            // Convert the complete name into lowercase
            name = name.toLowerCase();

            // Capitalize the first letter
            String firstLetter = name.substring(0, 1).toUpperCase();

            // Get remaining characters
            String remainingLetters = name.substring(1);

            // Combine first letter and remaining letters
            String formattedName = firstLetter + remainingLetters;

            // Display formatted name
            System.out.println("Formatted Student Name: " + formattedName);
        }

        sc.close();
    }
}
