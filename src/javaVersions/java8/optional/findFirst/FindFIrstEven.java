package javaVersions.java8.optional.findFirst;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FindFIrstEven {

    public static void main(String[] args){
        List<Integer> list = Arrays.asList(3, 7, 1, 4, 9, 2, 8, 5); //List<Integer> list = Arrays.asList(1,3,5);
        Optional<Integer> firstEven = findFirstEven(list);
        System.out.println(firstEven.isPresent() ? firstEven.get(): "No even numbers found");
    }

    private static Optional<Integer> findFirstEven(List<Integer> list){
        return list.stream().filter(x -> x%2 == 0).findFirst();
    }

}
