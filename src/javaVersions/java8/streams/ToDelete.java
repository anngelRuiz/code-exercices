package javaVersions.java8.streams;

import java.util.*;
import java.util.stream.Collectors;

public class ToDelete {

    public static void main(String[] args) {
        List<String> words = Arrays.asList("apple", "banana", "kiwi", "grape", "pear", "bu");
        Map<Integer, List<String>> groupedByLength = groupWordsByTheirLengths(words);

        System.out.println("Grouped by length: " + groupedByLength);

        // Output:
        // Grouped by length: {4=[kiwi, pear], 5=[apple, grape], 6=[banana]}
    }


    private static Map<Integer, List<String>> groupWordsByTheirLengths(List<String> words){
        return words.stream().collect(Collectors.groupingBy(String::length));
    }


}
