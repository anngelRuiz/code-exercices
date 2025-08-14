package javaVersions.java8.optional;

import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

public class TestCode {

    public static void main(String[] args) {

        List<String> list = Arrays.asList("apple", "banana", "cherry", "date", "grape", "avocado");
        Optional<String> result = findAnyFruitStartingWitchC(list);
        result.ifPresent(System.out::println);
    }

    private static Optional<String> findAnyFruitStartingWitchC(List<String> list){
        return list.stream().filter(str -> str.toLowerCase().startsWith("c")).findAny();
    }

}


//Optional<String> op = Optional.of("angel");
//Optional<String> opUpper = op.map(String::toUpperCase);
//
//opUpper.ifPresent(System.out::println);