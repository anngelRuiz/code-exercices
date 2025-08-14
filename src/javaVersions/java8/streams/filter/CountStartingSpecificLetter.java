package javaVersions.java8.streams.filter;

import java.util.Arrays;
import java.util.List;

public class CountStartingSpecificLetter {

//    Input -> [apple, banana, aprictot, cherry]
//    Count: 2

    public static void main(String[] args) {
        List<String> list = Arrays.asList("apple", "banana", "aprictot", "cherry");
        System.out.println("Input -> " + list);
        long count = countStartingSpecificLetter(list);
        System.out.println("Count: " + count);
    }

    private static long countStartingSpecificLetterOrg(List<String> list){
        return list.stream().filter(word -> word.startsWith("a")).count();
    }

    private static long countStartingSpecificLetter(List<String> list){
        return list.stream().filter(str -> str.toLowerCase().startsWith("a")).count();
    }
}
