package javaVersions.java8.streams.mix;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterNamesMix {

    public static void main(String[] args) {
        filterNames_uppercase_distinct_sorted();
    }

    public static void filterNames_uppercase_distinct_sorted2() {
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eve", "Alice");

        List<String> filteredNames = names.stream()
                .filter(name -> name.length() > 3)
                .map(String::toUpperCase)
                .distinct()
                .sorted()
                .collect(Collectors.toList());

        System.out.println(filteredNames); // Output: [ALICE, CHARLIE, DAVID]
    }

    public static void filterNames_uppercase_distinct_sorted() {
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eve", "Alice");
        List<String> filteredNames = names.stream()
                .filter(str -> str.length() > 3)
                .map(String::toUpperCase)
                .distinct()
                .sorted()
                .toList();
        System.out.println(filteredNames);
    }
}
