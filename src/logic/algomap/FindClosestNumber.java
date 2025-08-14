package logic.algomap;

public class FindClosestNumber {

    public static int findClosestToZero(int[] nums) {
        // Initialize variable to hold the closest number
        int closest = Integer.MAX_VALUE;

        for (int num : nums) {
            // Check if we found a closer number
            if (Math.abs(num) < Math.abs(closest)) {
                closest = num; // Update closest if current num is closer
            } else if (Math.abs(num) == Math.abs(closest)) {
                // If they are equally close, take the larger one
                closest = Math.max(closest, num);
            }
        }

        return closest;
    }

    public static void main(String[] args) {
        int[] nums1 = {-4, -2, 1, 4, 8};
        System.out.println(findClosestToZero(nums1)); // Output: 1

        int[] nums2 = {2, -1, 1};
        System.out.println(findClosestToZero(nums2)); // Output: 1
    }
}
