package javaVersions.java8.function;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class Test {

    public static void main(String[] args) {

        List<String> names = Arrays.asList("angel", "armando", "alice");

        Function<String, String> toUpperCaseFunction = str -> str.toUpperCase();

        names.stream().map(toUpperCaseFunction).forEach(System.out::println);
    }
}
