package javaVersions.java8.streams.reduce;

import java.util.Arrays;
import java.util.List;

public class CalcaulateSum {

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        int sum = calculateSum(numbers);
        System.out.println(sum);
    }

    public static int calculateSum2(List<Integer> numbers){
        return numbers.stream().reduce(0, Integer::sum);
    }

    public static int calculateSum(List<Integer> numbers){

        //return numbers.stream().reduce(0, Integer::sum);
        //return numbers.stream().mapToInt(x -> x).sum();
        return numbers.stream().mapToInt(Integer::intValue).sum();
    }
}
