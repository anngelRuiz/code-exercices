package testExcercice;

import designpatterns.creational.factorymethod.PaymentMethod;

import java.text.MessageFormat;

public class PaymentsFactory {

    public static Payment create(PaymentsMethod paymentMethod) throws ClassNotFoundException {

        switch(paymentMethod){
            case CREDIT_CARD_PAYMENT ->  {
                return new CreditCardPayment();
            }
            case GOOGLE_PAYMENT -> {
                return new GooglePayement();
            }
            case PAYPAL_PAYMENT -> {
                return new PayPalPayment();
            }
            default -> {
                throw new ClassNotFoundException(MessageFormat.format("Payment not found for {0}", paymentMethod));
            }
        }

    }
}
