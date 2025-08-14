package javaVersions.java8.streams.distinct;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DistinctColors {

    public static void main(String[] args){
        List<String> list = Arrays.asList("red", "green", "blue", "red", "yellow", "green", "orange");
        System.out.println("Get unique elements");
        System.out.println("Input -> " + list);
        List<String> uniqueColorsList = distinctColors(list);
        System.out.println("Output -> " + uniqueColorsList);
    }

    private static List<String> distinctColorsOrg(List<String> list){
        return list.stream().distinct().collect(Collectors.toList());
    }

    private static List<String> distinctColors(List<String> list){
        return list.stream().distinct().collect(Collectors.toList());
    }
}
