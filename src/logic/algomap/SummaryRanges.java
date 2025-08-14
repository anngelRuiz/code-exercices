package logic.algomap;

import java.util.ArrayList;
import java.util.List;

public class SummaryRanges {

    public static void main(String[] args) {

        // Example test cases
        int[] nums1 = {0, 1, 2, 4, 5, 7};
        //System.out.println(summaryRanges(nums1)); // Output: ["0->2", "4->5", "7"]

        int[] nums2 = {0, 2, 3, 4, 6, 8, 9};
        System.out.println(summaryRanges(nums2)); // Output: ["0", "2->4", "6", "8->9"]
    }
    public static List<String> summaryRanges(int[] nums) {
        List<String> rangesList = new ArrayList<>();

            if (nums == null || nums.length == 0) {
            return rangesList; // Return empty list for null or empty input
        }

        int startRange = nums[0]; // Start of the current range

        for (int i = 1; i < nums.length; i++) { // Use < instead of <=
            // Check if current number is not consecutive
            if (nums[i] != nums[i - 1] + 1) {
                int endRange = nums[i - 1]; // End of the current range
                // Create the range string
                if (startRange == endRange) {
                    rangesList.add(String.valueOf(startRange)); // Single number
                } else {
                    rangesList.add(startRange + "->" + endRange); // Range
                }
                startRange = nums[i]; // Update startRange for next potential range
            }
        }

        // Handle the last range after exiting the loop
        int endRange = nums[nums.length - 1];
            if (startRange == endRange) {
            rangesList.add(String.valueOf(startRange)); // Single number
        } else {
            rangesList.add(startRange + "->" + endRange); // Range
        }

        return rangesList; // Return final list of ranges
    }

}
