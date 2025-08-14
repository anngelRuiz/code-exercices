package javaVersions.java8.streams.map;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CapitalNames {

    public static void main(String[] args){
        System.out.println("Convert Strings to Capital Names");

        List<String> list = Arrays.asList("angel", "luis", "alex", "jorge", "myley", "alice");
        System.out.println("Input ->  " + list);
        list = capitalNames(list);
        System.out.println("Output -> " + list);
    }

    private static List<String> capitalNamesOrg(List<String> list){
        return list.stream().map(s -> Character.toUpperCase(s.charAt(0)) + s.substring(1)).collect(Collectors.toList());
    }

    private static List<String> capitalNames(List<String> list){
        return list.stream().map(name -> Character.toUpperCase(name.charAt(0)) + name.substring(1)).toList();
    }
}
