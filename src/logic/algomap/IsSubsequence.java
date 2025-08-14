package logic.algomap;

public class IsSubsequence {

    public static void main(String[] args) {
        // Example 1
        String s1 = "abc";
        String t1 = "ahbgdc";
        System.out.println(isSubsequence(s1, t1)); // Output: true

        // Example 2
        String s2 = "axc";
        String t2 = "ahbgdc";
        System.out.println(isSubsequence(s2, t2)); // Output: false
    }

    public static boolean isSubsequence(String s, String t) {
        // Pointers for both strings
        int sIndex = 0;
        int tIndex = 0;

        // Iterate through both strings
        while (sIndex < s.length() && tIndex < t.length()) {
            // If characters match, move the pointer in s
            if (s.charAt(sIndex) == t.charAt(tIndex)) {
                sIndex++;
            }
            // Always move the pointer in t
            tIndex++;
        }

        // If we have traversed all characters of s, it is a subsequence
        return sIndex == s.length();
    }

}
