package javaVersions.java8.streams.mix;

import java.util.Arrays;
import java.util.List;

public class SumSquaresEvenNumbers {
    //Sum of Squares of Even Numbers (filter, mapToInt, sum)

    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6);
        int sumOfSquares = sumSquaresOfEvenNumbers(nums);
        System.out.println("Sum of squares of even numbers: " + sumOfSquares);
    }

    private static int sumSquaresOfEvenNumbers2(List<Integer> nums){
        return nums.stream().filter(num -> num % 2 == 0).mapToInt(num -> num * num).sum();
    }

    private static int sumSquaresOfEvenNumbers3(List<Integer> nums){
        return nums.stream().filter(num -> num % 2 == 0).peek(System.out::println).mapToInt(num -> num * num).peek(System.out::println).sum();
    }

    private static int sumSquaresOfEvenNumbers(List<Integer> nums){
        return nums.stream().filter(x -> x%2==0).peek(System.out::println).mapToInt(x -> x * x).sum();
    }

}
