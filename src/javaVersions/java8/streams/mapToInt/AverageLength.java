package javaVersions.java8.streams.mapToInt;

import java.util.List;

public class AverageLength {

    public static void main(String[] args) {
        List<String> strings = List.of("apple", "banana", "orange", "grape", "kiwi");
        double averageLength = calculateAverageStringLength(strings);
        System.out.println("Average length of strings: " + averageLength);
        // Output: Average length of strings: 5.2
    }

    public static double calculateAverageStringLengthOrg(List<String> strings) {
        return strings.stream().mapToInt(String::length).average().orElse(0.0);
    }

    public static double calculateAverageStringLength(List<String> strings) {
        return strings.stream().mapToInt(String::length).average().orElse(0.0);
    }

}
