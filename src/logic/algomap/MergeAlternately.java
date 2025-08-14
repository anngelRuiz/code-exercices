package logic.algomap;

public class MergeAlternately {

    public static void main(String[] args) {
        // Test case 1
        System.out.println(mergeAlternately("abc", "pqr")); // Output: "apbqcr"

        // Test case 2
        System.out.println(mergeAlternately("ab", "pqrs")); // Output: "apbqrs"

        // Test case 3
        System.out.println(mergeAlternately("abcd", "pq")); // Output: "apbqcd"
    }

    public static String mergeAlternately(String word1, String word2) {
        StringBuilder merged = new StringBuilder();

        int length1 = word1.length();
        int length2 = word2.length();
        int minLength = Math.min(length1, length2);

        // Merge characters alternately
        for (int i = 0; i < minLength; i++) {
            merged.append(word1.charAt(i));
            merged.append(word2.charAt(i));
        }

        // Append remaining characters from the longer string
        if (length1 > minLength) {
            merged.append(word1.substring(minLength));
        } else if (length2 > minLength) {
            merged.append(word2.substring(minLength));
        }

        return merged.toString();
    }

}
