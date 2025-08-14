package logic;

import java.util.Arrays;

// Leetcode
public class PlusOne {

    public static void main(String[] args) {
        int[] result1 = plusOne(new int[]{1, 2, 3});
        System.out.println(Arrays.toString(result1)); // Output: [1, 2, 4]

        int[] result2 = plusOne(new int[]{4, 3, 2, 1});
        System.out.println(Arrays.toString(result2)); // Output: [4, 3, 2, 2]

        int[] result3 = plusOne(new int[]{9});
        System.out.println(Arrays.toString(result3)); // Output: [1, 0]
    }

    public static int[] plusOne(int[] digits) {
        int n = digits.length;

        // Start from the last digit
        for (int i = n - 1; i >= 0; i--) {
            // Increment the current digit
            if (digits[i] < 9) {
                digits[i]++;
                return digits; // No carry, return immediately
            }
            // Set current digit to 0 and continue to carry over
            digits[i] = 0;
        }

        // If we exit the loop, it means we have a carry for a new most significant digit
        int[] newNumber = new int[n + 1];
        newNumber[0] = 1; // Set first digit to 1
        return newNumber; // The rest are already initialized to 0
    }
}
