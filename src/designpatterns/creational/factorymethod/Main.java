package designpatterns.creational.factorymethod;

import java.math.BigDecimal;

public class Main {


    public static void main(String[] args){
        try {
            Payment payment = PaymentFactory.create(PaymentMethod.PAYPAL);
            payment.pay(new BigDecimal("1000.00"));
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}

// Create Interface
// Create implementations using the Inferface
// Implement logic in each Implementation
// Create Factory Class to create new objects (Payments) Ex. PaymentFactory

// https://www.youtube.com/watch?v=iTfa97vXCAo