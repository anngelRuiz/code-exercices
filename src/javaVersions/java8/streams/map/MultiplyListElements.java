package javaVersions.java8.streams.map;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MultiplyListElements {

    public static void main(String[] args){
        System.out.println("Multiply list elements");

        List<Integer> list = Arrays.asList(1,2,3,4,5);
        System.out.println("Input ->  " + list);
        list = multiplyListElements(list);
        System.out.println("Output -> " + list);
        // Output: [1, 4, 9, 16, 25]
    }

    private static List<Integer> multiplyListElementsOrg(List<Integer> list){
        return list.stream().map(x -> x * x).collect(Collectors.toList());
    }

    private static List<Integer> multiplyListElements(List<Integer> list){
        return list.stream().map( x -> x * x).toList();
    }

}
