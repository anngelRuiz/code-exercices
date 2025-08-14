package todelete.designpatterns;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) throws ClassNotFoundException {
        Payment payment = PaymentFactory.create(PaymentMethod.CREDIT_CARD_PAYMENT);
        payment.pay(new BigDecimal(100.00));
        System.out.println("Done");
    }
}
