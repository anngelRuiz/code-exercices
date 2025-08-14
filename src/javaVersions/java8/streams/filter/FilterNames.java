package javaVersions.java8.streams.filter;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterNames {

    // [Angel, Alex, alice]

    public static void main(String[] args){
        List<String> list = Arrays.asList("Angel", "Luis", "Alex", "Jorge", "Myley", "alice");
        List<String> filteredList = filterListNames(list);
        System.out.println(filteredList);
    }

    private static List<String> filterListNamesOrg(List<String> list){
        return list.stream().filter(s -> s.toLowerCase().startsWith("a")).collect(Collectors.toList());
    }

    private static List<String> filterListNames(List<String> list){
        return list.stream().filter(str -> str.startsWith("a")).collect(Collectors.toList());
    }
}
