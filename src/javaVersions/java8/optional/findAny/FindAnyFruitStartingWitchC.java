package javaVersions.java8.optional.findAny;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FindAnyFruitStartingWitchC {

    public static void main(String[] args){
        List<String> list = Arrays.asList("apple", "banana", "cherry", "date", "grape", "avocado");
        Optional<String> result = findAnyFruitStartingWitchC(list);
        System.out.println(result.isPresent() ? result.get(): "No even numbers found");
    }

    private static Optional<String> findAnyFruitStartingWitchC(List<String> list){
        return list.parallelStream().filter(fruit -> fruit.startsWith("a")).findAny();
    }

}
