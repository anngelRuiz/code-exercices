package javaVersions.java8.methodReference;


import java.util.function.Function;

class MathUtils{

    static int square(int x){
        return x * x;
    }
}

public class ReferenceStaticMethod {

    public static void main(String[] args) {
        Function<Integer, Integer> squareFunction = MathUtils::square;
        int squareResult = squareFunction.apply(5);
        System.out.println("Squaring 5 = " + squareResult);

    }

}

