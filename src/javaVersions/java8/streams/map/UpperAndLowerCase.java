package javaVersions.java8.streams.map;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class UpperAndLowerCase {

    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        List<String> upperCaseNames = upperCaseOrg(names);
        List<String> lowerCaseNames = lowerCase(names);

        System.out.println("Uppercase Names: " + upperCaseNames);
        System.out.println("Lowercase Names: " + lowerCaseNames);
    }

    private static List<String> upperCaseOrg(List<String> list){
        return list.stream().map(String::toUpperCase).collect(Collectors.toList());
    }

    private static List<String> lowerCaseOrg(List<String> list){
        return list.stream().map(String::toLowerCase).collect(Collectors.toList());
    }

    private static List<String> lowerCase(List<String> list){
        return list.stream().map(name -> name.toLowerCase()).toList();
    }
}
