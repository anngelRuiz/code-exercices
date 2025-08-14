package logic;

public class LongestCommonPrefix {

    public static void main(String[] args){
        //String[] strs = new String[]{"flower","flow","flight"};
        String[] strs = new String[]{"flower","light","flow"};
        String[] strs2=  new String[]{"dog","racecar","car"};
        System.out.println(longestCommonPrefix(strs));
    }

    private static String longestCommonPrefix(String[] strs){
        // Check for edge cases
        if (strs == null || strs.length == 0) {
            return "";
        }

        // Start with the first string as the initial prefix
        String prefix = strs[0];

        // Iterate through all strings in the array
        for (int i = 1; i < strs.length; i++) {
            // Update the prefix by comparing it with each string
            while (strs[i].indexOf(prefix) != 0) {
                // Reduce prefix by one character from the end
                prefix = prefix.substring(0, prefix.length() - 1);
                // If there's no common prefix, return an empty string
                if (prefix.isEmpty()) {
                    return "";
                }
            }
        }

        return prefix;
    }

}
