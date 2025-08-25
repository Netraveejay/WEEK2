public class StringArrays {

    // Method 1: Find the longest name
    public static String findLongestName(String[] names) {
        String longest = names[0];
        for (String name : names) {
            if (name.length() > longest.length()) {
                longest = name;
            }
        }
        return longest;
    }

    // Method 2: Count how many names start with a given letter (case-insensitive)
    public static int countNamesStartingWith(String[] names, char letter) {
        int count = 0;
        char target = Character.toLowerCase(letter);

        for (String name : names) {
            if (!name.isEmpty() && Character.toLowerCase(name.charAt(0)) == target) {
                count++;
            }
        }
        return count;
    }

    // Method 3: Format names to "Last, First"
    public static String[] formatNames(String[] names) {
        String[] formatted = new String[names.length];
        for (int i = 0; i < names.length; i++) {
            String[] parts = names[i].split(" ");
            if (parts.length == 2) {
                formatted[i] = parts[1] + ", " + parts[0];
            } else {
                formatted[i] = names[i]; // fallback if not exactly "First Last"
            }
        }
        return formatted;
    }

    // Main method to test everything
    public static void main(String[] args) {
        String[] students = {"John Smith", "Alice Johnson", "Bob Brown",
                "Carol Davis", "David Wilson"};

        // Test 1: Find the longest name
        System.out.println("Longest Name: " + findLongestName(students));

        // Test 2: Count names starting with 'A'
        System.out.println("Names starting with 'A': " + countNamesStartingWith(students, 'A'));

        // Test 3: Format names to "Last, First"
        System.out.println("Formatted Names:");
        String[] formatted = formatNames(students);
        for (String name : formatted) {
            System.out.println(name);
        }
    }
}
