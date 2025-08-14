package javaVersions.java8.streams.mapToInt;

import java.util.Arrays;
import java.util.List;

public class maximumAndMinimum {

    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(3, 1, 4, 1, 5, 9);
        System.out.println("Input -> " + nums);
        System.out.println("Min: " + findMin(nums));
        System.out.println("Max: " + findMax(nums));
    }

    private static int findMin(List<Integer> nums){
        return nums.stream().mapToInt(Integer::intValue).min().orElseThrow();
    }

    private static int findMax(List<Integer> nums){
        return nums.stream().mapToInt(Integer::intValue).max().orElseThrow();
    }

    private static int test(List<Integer> nums){
        return nums.stream().mapToInt(Integer::intValue).max().orElseThrow();
    }
}
