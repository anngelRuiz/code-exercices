package bestPractices;

import java.math.BigDecimal;

public class FloatAndDouble {

    public static void main(String[] args){
        showBadPractice();
        showGoodPractice1();
        showGoodPractice2();
    }

    private static void showBadPractice(){
        System.out.println("-- Bad Practice --");
        double budgetUsd = 1.00;
        double itemPriceUsd = 0.1;

        System.out.println("Initial budget: " + budgetUsd);
        System.out.println("Item Price: " + itemPriceUsd);
        System.out.println("Money left after buying 9 items: " + (budgetUsd - itemPriceUsd * 9));

        /*
            Expected result
            1.0 - (0.1 * 9)
            = 1.0 - 0.9
            = 0.1
        */
    }

    private static void showGoodPractice1(){
        System.out.println("\n-- Good Practice 2 --");
        int budgetUsd = 100;
        int itemPriceUsd = 10;

        System.out.println("Initial budget: " + budgetUsd);
        System.out.println("Item Price: " + itemPriceUsd);
        System.out.println("Money left after buying 9 items: " + (budgetUsd - itemPriceUsd * 9));
    }

    private static void showGoodPractice2(){
        System.out.println("\n-- Good Practice 2 --");
        BigDecimal budgetUsd = new BigDecimal("1.0");
        BigDecimal itemPriceUsd = new BigDecimal("0.1");


        System.out.println("Initial budget: " + budgetUsd);
        System.out.println("Item Price: " + itemPriceUsd);
        System.out.println("Money left after buying 9 items: " + (budgetUsd.subtract(itemPriceUsd.multiply(new BigDecimal("9.0")))));
    }

}

/*
For quick calculation that don't need fulll precision:
float
double

For calculations that need full precision (e.g. money):
int
BigDecimal
long
*/