package javaVersions.java8.streams.sorted;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SortedList {

    public static void main(String[] args){
        List<Integer> list = Arrays.asList(9,8,7,6,5,4,3,2,1);
        list = sortList(list);
        System.out.println(list);
    }

    private static List<Integer> sortList2(List<Integer> list){
        return list.stream().sorted().collect(Collectors.toList());
    }

    private static List<Integer> sortList(List<Integer> list){
        return list.stream().sorted().toList();
    }
}
