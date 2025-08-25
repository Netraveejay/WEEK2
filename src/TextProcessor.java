import java.util.*;

public class TextProcessor {

    // Method to clean and validate input
    public static String cleanInput(String input) {
        input = input.trim().replaceAll("\\s+", " ");
        String[] words = input.toLowerCase().split(" ");
        StringBuilder cleaned = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty()) {
                cleaned.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1))
                        .append(" ");
            }
        }
        return cleaned.toString().trim();
    }

    // Method to analyze text
    public static void analyzeText(String text) {
        String[] words = text.split("\\s+");
        int wordCount = words.length;
        int charCount = text.replaceAll("\\s+", "").length();
        int sentenceCount = text.split("[.!?]").length;

        String longestWord = "";
        for (String w : words) {
            if (w.length() > longestWord.length()) {
                longestWord = w;
            }
        }

        Map<Character, Integer> freq = new HashMap<>();
        for (char c : text.replaceAll("\\s+", "").toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        char mostCommon = ' ';
        int maxFreq = 0;
        for (Map.Entry<Character, Integer> e : freq.entrySet()) {
            if (e.getValue() > maxFreq) {
                mostCommon = e.getKey();
                maxFreq = e.getValue();
            }
        }

        System.out.println("Word count: " + wordCount);
        System.out.println("Sentence count: " + sentenceCount);
        System.out.println("Character count (excluding spaces): " + charCount);
        System.out.println("Longest word: " + longestWord);
        System.out.println("Most common character: " + mostCommon);
    }

    // Method to create word array and sort alphabetically
    public static String[] getWordsSorted(String text) {
        String cleaned = text.replaceAll("[^a-zA-Z ]", "").toLowerCase();
        String[] words = cleaned.split("\\s+");
        Arrays.sort(words);
        return words;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== TEXT PROCESSOR ===");
        System.out.print("Enter a paragraph: ");
        String paragraph = scanner.nextLine();

        String cleaned = cleanInput(paragraph);
        System.out.println("\nCleaned Text: " + cleaned);

        System.out.println("\n--- Analysis ---");
        analyzeText(cleaned);

        System.out.println("\n--- Sorted Words ---");
        String[] sortedWords = getWordsSorted(cleaned);
        for (String w : sortedWords) {
            System.out.println(w);
        }

        System.out.print("\nSearch for a word: ");
        String search = scanner.nextLine().toLowerCase();
        boolean found = Arrays.asList(sortedWords).contains(search);
        System.out.println("Word found? " + found);

        scanner.close();
    }
}
