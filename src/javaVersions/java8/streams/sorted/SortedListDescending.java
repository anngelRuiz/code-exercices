package javaVersions.java8.streams.sorted;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortedListDescending {
    public static void main(String[] args){
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9);
        list = sortList(list);
        System.out.println(list);
    }

    private static List<Integer> sortList2(List<Integer> list){
        return list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
    }

    private static List<Integer> sortList(List<Integer> list){
        return list.stream().sorted(Comparator.reverseOrder()).toList();
    }
}
