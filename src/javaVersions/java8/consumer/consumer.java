package javaVersions.java8.consumer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class consumer {

    public static void main(String[] args) {
        printListOfNames();
        System.out.println("----------------------------------");
        printLengthOfStrings();
        printTest();
    }

    private static void printListOfNames(){
        List<String> names = Arrays.asList("Angel", "Armando", "Alice");

        Consumer<String> printName = name -> System.out.println(name);


        names.forEach(printName);
    }

    private static void printLengthOfStrings(){
        List<String> strings = Arrays.asList("Java", "Python", "JavaScript", "C++");

        Consumer<String> printLength = str -> System.out.println(str + " length: " +str.length());

        strings.forEach(printLength);
    }

    private static void printTest(){
        List<String> strings = Arrays.asList("Java", "Python", "JavaScript", "C++");

        Consumer<String> printLnegth = str -> System.out.println(str + " length: " + str.length());

        //using 1 way
        strings.forEach(printLnegth);

        //using 2 way
        printLnegth.accept("hello");
    }
}
