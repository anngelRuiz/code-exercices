package javaVersions.java8.streams.anyMatch;

import java.util.Arrays;
import java.util.List;

public class ContainsSpecificElm {

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        boolean containsThree = checkIfContainsNumber(numbers, 3);
        System.out.println("Contains 3: " + containsThree);
    }

    public static boolean checkIfContainsNumber2(List<Integer> numbers, int targetNumber) {
        return numbers.stream().anyMatch( n -> n == targetNumber);
    }

    public static boolean checkIfContainsNumber(List<Integer> numbers, int targetNumber) {
        return numbers.stream().anyMatch(x -> x==targetNumber);
    }

}
