package javaVersions.java8.streams.collect;

import java.util.List;
import java.util.stream.Collectors;

public class ConcatenateAllStrings {

    public static void main(String[] args) {
        List<String> strings = List.of("Hello", " ", "World", "!");
        String concatenatedString = concatenateStrings(strings);
        System.out.println("Concatenated string: " + concatenatedString);
    }

    public static String concatenateStringsOrig(List<String> strings) {
        return strings.stream().collect(Collectors.joining());
    }

    public static String concatenateStrings(List<String> strings) {
        return strings.stream().collect(Collectors.joining());
    }


}
