package javaVersions.java8.streams.map;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class NamesLength {

    public static void main(String[] args){
        List<String> list = Arrays.asList("angel", "luis", "alex", "jorge", "myley", "alice");
        List<Integer> lengthsList = getNamesLengths(list);
        System.out.println(lengthsList);
        // Output: [5, 4, 4, 5, 5, 5]
    }

    private static List<Integer> getNamesLengthsOrg(List<String> list){
        return list.stream().map(String::length).collect(Collectors.toList());
    }

    private static List<Integer> getNamesLengths(List<String> list){
        return list.stream().map(str -> str.length()).toList();
    }
}
