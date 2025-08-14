package javaVersions.java8.streams.filter;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindEvenNumbers {

//    Input -> [1, 2, 3, 4, 5, 6, 7, 8, 9]
//    Output -> [2, 4, 6, 8]

    public static void main(String[] args){
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9);
        System.out.println("Input -> " + list);
        list = findEvenNumbers(list);
        System.out.println("Output -> " + list);
    }

    private static List<Integer> findEvenNumbersOrg(List<Integer> list){
        return list.stream().filter(x -> x%2 == 0).collect(Collectors.toList());
    }

    private static List<Integer> findEvenNumbers(List<Integer> list){
        return list.stream().filter(num -> num % 2 ==0).toList();
    }

}