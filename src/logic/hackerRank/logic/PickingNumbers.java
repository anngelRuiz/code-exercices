package logic.hackerRank.logic;

import java.util.HashMap;
import java.util.Map;

public class PickingNumbers {

    static int pickingNumbers(int[] a) {
        // Create a frequency map to count occurrences of each number
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for (int num : a) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        int maxSubarrayLength = 0;

        // Iterate through the frequency map and find the maximum subarray length
        for (int num : frequencyMap.keySet()) {
            int currentLength = frequencyMap.get(num);
            int nextLength = frequencyMap.getOrDefault(num + 1, 0);

            // Update maxSubarrayLength if currentLength + nextLength is greater
            maxSubarrayLength = Math.max(maxSubarrayLength, currentLength + nextLength);
        }

        return maxSubarrayLength;
    }

    public static void main(String[] args) {
        //int[] arr1 = {4, 6, 5, 3, 3, 1};
        int[] arr2 = {1, 2, 2, 3, 1, 2};

        //System.out.println("Sample Output 0: " + pickingNumbers(arr1)); // Output: 3
        System.out.println("Sample Output 1: " + pickingNumbers(arr2)); // Output: 5
    }

}

//https://www.hackerrank.com/challenges/picking-numbers/problem?isFullScreen=true
