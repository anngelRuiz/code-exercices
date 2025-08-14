package logic.arrays;

public class ArrayMissingNumber {


    public static void main(String[] args){
        int[] nums = {0, 1};
        System.out.println(missingNumber(nums));
    }

    public static int missingNumber(int[] nums) {
        int n = nums.length;

        // Calculate the sum of numbers from 0 to n
        int expectedSum = n * (n + 1) / 2;

        // Calculate the sum of elements in the array
        int actualSum = 0;
        for (int num : nums) {
            actualSum += num;
        }

        // The missing number is the difference between expected and actual sums
        return expectedSum - actualSum;
    }
}


//https://leetcode.com/problems/missing-number/description/