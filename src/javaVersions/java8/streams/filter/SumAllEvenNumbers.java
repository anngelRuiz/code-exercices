package javaVersions.java8.streams.filter;

import java.util.List;

public class SumAllEvenNumbers {

    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        System.out.println("Sum of even numbers");
        System.out.println("Input -> " + numbers);
        int evenSum = calculateEvenNumberSum(numbers);
        System.out.println("Output -> " + evenSum);

    }

    public static int calculateEvenNumberSumOrg(List<Integer> numbers) {
        return numbers.stream().filter(n -> n %2==0).mapToInt(n ->n).sum();
    }

    public static int calculateEvenNumberSum(List<Integer> numbers) {
        return numbers.stream().filter(x-> x%2==0).mapToInt(x->x).sum();
    }

}
