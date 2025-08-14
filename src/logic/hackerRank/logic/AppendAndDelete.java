package logic.hackerRank.logic;

public class AppendAndDelete {

    public static void main(String[] args) {
        String s = "hackerhappy";
        String t = "hackerrank";
        int k = 9;

//        if (canConvert(s, t, k)) {
//            System.out.println("Yes");
//        } else {
//            System.out.println("No");
//        }
    }

    public static boolean appendAndDelete(String s, String t, int k) {
        int commonLength = 0; // Length of common prefix between s and t

        // Find the length of common prefix between s and t
        for (int i = 0; i < Math.min(s.length(), t.length()); i++) {
            if (s.charAt(i) == t.charAt(i)) {
                commonLength++;
            } else {
                break;
            }
        }

        int minOperations = (s.length() - commonLength) + (t.length() - commonLength); // Minimum operations needed
        int remainingOperations = k - minOperations; // Remaining operations after using minimum required operations

        // If remaining operations are non-negative and either:
        // - It's possible to perform the remaining operations exactly
        // - Remaining operations are more than the remaining length of t (thus can fully append t to s)
        return (remainingOperations >= 0 && (remainingOperations % 2 == 0 || remainingOperations >= t.length()));
    }

}
