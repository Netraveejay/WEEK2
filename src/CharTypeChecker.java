import java.util.Scanner;

public class CharTypeChecker {

    static String checkCharType(char ch) {
        if (!Character.isLetter(ch)) return "Not a Letter";
        ch = Character.toLowerCase(ch);
        if ("aeiou".indexOf(ch) != -1) return "Vowel";
        return "Consonant";
    }

    static String[][] analyzeString(String str) {
        String[][] result = new String[str.length()][2];
        for (int i = 0; i < str.length(); i++) {
            result[i][0] = String.valueOf(str.charAt(i));
            result[i][1] = checkCharType(str.charAt(i));
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        String[][] table = analyzeString(input);

        System.out.println("\nCharacter\tType");
        for (String[] row : table) {
            System.out.println(row[0] + "\t\t" + row[1]);
        }

        sc.close();
    }
}
