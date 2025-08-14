package javaVersions.java8.predicate;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class BasicPredicate {

    public static void main(String[] args){
//        predicateLessThen20();
//        predicateLengthLessThen5();
//        predicateIsEven();
        predicateTest();
    }

    public static void predicateLessThen20(){
        Predicate<Integer> predicate = i -> i<20;

        System.out.println(predicate.test(10));
        System.out.println(predicate.test(30));
    }

    public static void predicateLengthLessThen5(){
        Predicate<String> predicate = s -> s.length() < 5;

        System.out.println(predicate.test("angel"));
        System.out.println(predicate.test("te"));
    }

    public static void predicateIsEven(){
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        // Define Predicate to test if a number is even
        Predicate<Integer> isEvenPredicate = num -> num % 2 ==0;

        // Use the Predicate to filter the list ang get only the even numbers
        numbers.stream().filter(isEvenPredicate).forEach(System.out::println);
    }

    private static void predicateTest(){
        Predicate<Integer> isGreater20 = num -> num > 20;

        System.out.println(isGreater20.test(19));
    }
}
