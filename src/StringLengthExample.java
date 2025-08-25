import java.util.Scanner;

public class StringLengthExample {

    // Method to find length without using length()
    static int findLength(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count);  // keep checking chars
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            // when out of range -> return count
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.next();

        int userLength = findLength(input);
        int builtInLength = input.length();

        System.out.println("Calculated Length (User Method): " + userLength);
        System.out.println("Length using length() method: " + builtInLength);

        sc.close();
    }
}
