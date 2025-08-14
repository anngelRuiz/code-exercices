package todelete.designpatterns;

import java.text.MessageFormat;

public class PaymentFactory {

    public static Payment create(PaymentMethod paymentMethod) throws ClassNotFoundException{

        switch (paymentMethod){
            case PaymentMethod.CREDIT_CARD_PAYMENT -> {
                return new CreditCardPayment();
            }
            case PaymentMethod.APPLE_CARD_PAYMENT -> {
                return new AppleCardPayment();
            }
            default -> throw new ClassNotFoundException(MessageFormat.format("${0} is not currently supported as a payment method", paymentMethod));
        }
    }
}
