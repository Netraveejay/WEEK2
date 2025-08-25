import java.util.Scanner;

public class StringMethods {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask for user input
        System.out.print("Enter your full name (first and last): ");
        String fullName = scanner.nextLine();

        System.out.print("Enter your favorite programming language: ");
        String favLang = scanner.nextLine();

        System.out.print("Write a sentence about your programming experience: ");
        String sentence = scanner.nextLine();

        // Extract first and last name
        String[] nameParts = fullName.split(" ");
        String firstName = nameParts[0];
        String lastName = (nameParts.length > 1) ? nameParts[1] : "";

        // Count characters in sentence (excluding spaces)
        String sentenceNoSpaces = sentence.replace(" ", "");
        int charCount = sentenceNoSpaces.length();

        // Convert favorite language to uppercase
        String favLangUpper = favLang.toUpperCase();

        // Display formatted summary
        System.out.println("\n--- SUMMARY ---");
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Favorite Language (uppercase): " + favLangUpper);
        System.out.println("Sentence character count (excluding spaces): " + charCount);
        System.out.println("Your sentence: \"" + sentence + "\"");

        scanner.close();
    }
}
