package testExcercice;

import java.math.BigDecimal;
import java.text.MessageFormat;

public class CreditCardPayment implements Payment{

    @Override
    public void pay(BigDecimal amount) {
        System.out.println(MessageFormat.format("Payment using a CreditCard amount: ${0}", amount));
    }

}
