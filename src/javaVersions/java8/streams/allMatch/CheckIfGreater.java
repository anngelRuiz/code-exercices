package javaVersions.java8.streams.allMatch;

import java.util.List;

public class CheckIfGreater {

    public static void main(String[] args) {
        List<Integer> numbers = List.of(10, 20, 30, 40, 50);
        int threshold = 9;
        boolean result = areAllElementsGreaterThan2(numbers, threshold);
        System.out.println("Input -> [10, 20, 30, 40, 50]");
        System.out.println("Are all elements greater than " + threshold + "? " + result);
    }

    public static boolean areAllElementsGreaterThan(List<Integer> numbers, int threshold) {
        return numbers.stream().allMatch(n -> n > threshold);
    }


    public static boolean areAllElementsGreaterThan2(List<Integer> numbers, int threshhold){
        return numbers.stream().allMatch(x -> x>threshhold);
    }

}
