package javaVersions.java8.streams.max;

import java.util.List;
import java.util.Optional;

public class FindMaximum {

    public static void main(String[] args) {
        List<Integer> numbers = List.of(3, 7, 2, 9, 5);
        int maxNumber = findMaxNumber(numbers);
        System.out.println("Maximum number: " + maxNumber);
    }

    public static int findMaxNumber2(List<Integer> numbers) {
        Optional<Integer> max = numbers.stream().max(Integer::compareTo);
        return max.orElse(Integer.MIN_VALUE);
    }

    public static int findMaxNumber(List<Integer> numbers) {
        Optional<Integer> minOp = numbers.stream().min(Integer::compareTo);
        return minOp.orElse(0);
    }
}
