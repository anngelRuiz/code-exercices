package javaVersions.java8.streams.mapToInt;

import java.util.Arrays;
import java.util.List;

public class AverageNumber {

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        double average = calculateAverage(numbers);
        System.out.println("Average: " + average);
        // Output: Average: 3.0
    }

    private static double calculateAverage2(List<Integer> nums){
        return nums.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
    }

    private static double calculateAverage(List<Integer> nums){
        return nums.stream().mapToInt(Integer::intValue).average().orElse(0.0);
    }
}
