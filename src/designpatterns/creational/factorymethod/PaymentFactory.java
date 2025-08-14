package designpatterns.creational.factorymethod;

import java.text.MessageFormat;

public class PaymentFactory {

    public static Payment create(PaymentMethod paymentMethod) throws ClassNotFoundException {
        switch (paymentMethod){
            case CREADIT_CARD -> {
                return new CreditCardPayment();
            }
            case PAYPAL -> {
                return new PayPalPayment();
            }
            case GOOGLE_PAY -> {
                return new GooglePayment();
            }
            default -> {
                throw new UnsupportedOperationException(MessageFormat.format(
                        "{0} is not currently supported as a payment method", paymentMethod
                ));
            }
        }
    }
}
