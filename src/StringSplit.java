import java.util.Scanner;

public class StringSplit {

    // Method to split string manually
    static String[] manualSplit(String str) {
        int count = 1;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ' ') count++;
        }

        String[] words = new String[count];
        int start = 0, wordIndex = 0;

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ' ') {
                words[wordIndex++] = str.substring(start, i);
                start = i + 1;
            }
        }
        words[wordIndex] = str.substring(start); // last word
        return words;
    }

    // Compare two arrays
    static boolean compareArrays(String[] arr1, String[] arr2) {
        if (arr1.length != arr2.length) return false;
        for (int i = 0; i < arr1.length; i++) {
            if (!arr1[i].equals(arr2[i])) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();

        String[] manual = manualSplit(text);
        String[] builtIn = text.split(" ");

        boolean same = compareArrays(manual, builtIn);

        System.out.println("Manual Split: ");
        for (String word : manual) System.out.print(word + " | ");

        System.out.println("\nBuilt-in Split: ");
        for (String word : builtIn) System.out.print(word + " | ");

        System.out.println("\nBoth same? " + same);

        sc.close();
    }
}
