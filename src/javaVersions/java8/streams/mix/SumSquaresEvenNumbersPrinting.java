package javaVersions.java8.streams.mix;

import java.util.Arrays;
import java.util.List;

public class SumSquaresEvenNumbersPrinting {

    public static void main(String[] args) {
        sumSquaresEvenNumbersPrinting();
    }

    public static void sumSquaresEvenNumbersPrintingOrg() {
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6);
        System.out.println(nums.stream().peek(n -> System.out.println(n)).mapToInt(n -> n * n).sum());
    }

    public static void sumSquaresEvenNumbersPrinting() {
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6);
        System.out.println(nums.stream().peek(System.out::println).mapToInt(num -> num * num).sum());

    }



}

/*
numbers.stream()
        .filter(n -> n % 2 == 0)
        .peek(n -> System.out.println("Even Number: " + n + ", Square: " + (n * n)))
        .mapToInt(n -> n * n)
        .sum();
 */
