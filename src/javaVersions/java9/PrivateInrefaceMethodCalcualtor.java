package javaVersions.java9;

public class PrivateInrefaceMethodCalcualtor implements Calculator {

    public static void main(String[] args) {

        PrivateInrefaceMethodCalcualtor calculator = new PrivateInrefaceMethodCalcualtor();
        System.out.println("Addition: " + calculator.add(5, 3));
        System.out.println("Subtraction: " + calculator.substract(5, 3));


    }

}


interface Calculator {

    default int add(int a, int b){
        return performOperation(a, b);
    }

    default int substract(int a, int b){
        return performOperation(a, -b);
    }

    private int performOperation(int a, int b){
        return a + b;
    }

//    private static Facturable esMasUrgente(Facturable a, Facturable b) {
//        return a.importeTotal() > b.importeTotal() ? a : b;
//    }

}
