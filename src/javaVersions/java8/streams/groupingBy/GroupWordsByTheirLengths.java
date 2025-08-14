package javaVersions.java8.streams.groupingBy;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupWordsByTheirLengths {

//    Group Words By Their Lengths
//    Input ->  [apple, banana, kiwi, grape, pear, bu]
//    Output -> {2=[bu], 4=[kiwi, pear], 5=[apple, grape], 6=[banana]}

    public static void main(String[] args) {
        System.out.println("Group Words By Their Lengths");

        List<String> words = Arrays.asList("apple", "banana", "kiwi", "grape", "pear", "bu");
        System.out.println("Input ->  " + words);

        Map<Integer, List<String>> groupedByLength = groupWordsByTheirLengths(words);

        System.out.println("Output -> " + groupedByLength);

    }

    private static Map<Integer, List<String>> groupWordsByTheirLengthsOrg(List<String> words){
        return words.stream().collect(Collectors.groupingBy(String::length));
    }

    private static Map<Integer, List<String>> groupWordsByTheirLengths(List<String> words){
        return words.stream().collect(Collectors.groupingBy(String::length));
    }

}
