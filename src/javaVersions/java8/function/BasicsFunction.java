package javaVersions.java8.function;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class BasicsFunction {

    public static void main(String[] args){
        //simpleUseFunction();
        //usingFunction();
        testFunction();
    }

    public static void simpleUseFunction(){
        Function<String, Integer> function = s -> s.length();

        System.out.println(function.apply("angel"));
    }

    public static void usingFunction(){
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

        //Define a Function to transform a string to Uppercase
        Function<String, String> toUpperCaseFunction = str -> str.toUpperCase();

        // Apply the transformation function to each element in the list
        names.stream().map(toUpperCaseFunction).forEach(System.out::println);
    }

    private static void testFunction(){
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        Function<String, String> toUpperCase = str -> str.toUpperCase();

        // 1.- how to use
        //names.stream().map(toUpperCase).forEach(System.out::println);

        // 2.,. how to use
        String result = toUpperCase.apply("hello");
        System.out.println(result);

    }

}
