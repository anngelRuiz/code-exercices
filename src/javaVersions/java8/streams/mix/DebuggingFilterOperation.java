package javaVersions.java8.streams.mix;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DebuggingFilterOperation {

    public static void main(String[] args) {
        debuggingFilterOperationTest();
    }


    public static void debuggingFilterOperationOrg(){
        List<String> words = Arrays.asList("cat", "dog", "elephant", "fox", "macumba");

        words.stream()
                .filter(word -> word.length() > 3)
                .peek(word -> System.out.println("Long word: " + word))
                .forEach(System.out::println);
    }

    public static void debuggingFilterOperation() {
        List<String> words = Arrays.asList("cat", "dog", "elephant", "fox", "macumba");

        List<String> result = words.stream()
                        .filter(str -> str.length() > 3)
                                .peek(System.out::println).toList();

        System.out.println("Result: " + result);
    }

    public static void debuggingFilterOperationTest() {
        List<String> words = Arrays.asList("cat", "dog", "elephant", "fox", "macumba");

        words.stream()
                .filter(word -> word.length()>3)
                .peek(word -> System.out.println("Long word: " + word))
                .forEach(System.out::println);
    }
}
