package logic;

import java.util.ArrayList;
import java.util.List;

/*
Approaches

String
 - Two pointers with String Builder
 - Two pointers with List Characters
 - String Builder with Reverse
 - Two pointers with Regex

int
Two pointers

*/

public class Palindrome {

    public static void main(String[] args){
        System.out.println(isPalindromeInteger(121));
        System.out.println(isPalindromeWithRegex("A man a plan a canal Panama"));

        //System.out.println(isPalindromeWithList("A man, a plan, a canal: Panama")); // Output: true

        // isPalindromeInteger()

        // isPalindromeWithStringBuilder()
        // isPalindromeWithList()
        // isPalindromeSBReverse()
        // isPalindromeWithRegex()
    }

    private static boolean isPalindromeInteger(int num){
        if (num < 0) {
            return false;
        }

        int temp = num;
        int sum = 0;

        while(temp > 0){
            int resMod = temp % 10;
            sum = (sum * 10) + resMod;
            temp /=10;
        }
        return num == sum;
    }

    public static boolean isPalindromeWithStringBuilder(String str) {
        StringBuilder sb = new StringBuilder();

        for(char c: str.toCharArray()){
            if(Character.isLetterOrDigit(c)){
                sb.append(Character.toLowerCase(c));
            }
        }

        String normalizedStr = sb.toString();

        int left = 0;
        int right = normalizedStr.length() -1;

        while(left < right){
            if(normalizedStr.charAt(left) != normalizedStr.charAt(right)){
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    public boolean isPalindromeWithList(String s) {
        List<Character> listChars = new ArrayList<>();

        // Collect only alphanumeric characters in lowercase
        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                listChars.add(Character.toLowerCase(c)); // Convert to lowercase
            }
        }

        int left = 0;
        int right = listChars.size() - 1;

        // Check for palindrome
        while (left < right) {
            if (listChars.get(left) != listChars.get(right)) {
                return false; // Not a palindrome
            }
            left++;
            right--;
        }

        return true; // It is a palindrome
    }

    public static boolean isPalindromeSBReverse(String s) {
        // Step 1: Normalize the string
        StringBuilder normalized = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                normalized.append(Character.toLowerCase(c));
            }
        }

        // Step 2: Check for palindrome
        String processed = normalized.toString();
        String reversed = normalized.reverse().toString(); // Reverse the normalized string

        return processed.equals(reversed); // Compare original and reversed strings
    }

    private static boolean isPalindromeWithRegex(String str){
        str = str.replaceAll("\\s", "").toLowerCase();
        int left = 0;
        int right = str.length() - 1;

        while(left < right){
            if(str.charAt(left) != str.charAt(right)){
                return false;
            }
            left ++;
            right --;
        }
        return true;
    }



}
