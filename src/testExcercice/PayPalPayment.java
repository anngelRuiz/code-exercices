package testExcercice;

import java.math.BigDecimal;
import java.text.MessageFormat;

public class PayPalPayment  implements Payment{

    @Override
    public void pay(BigDecimal amount) {
        System.out.println(MessageFormat.format("Payment using a PayPal amount: ${0}", amount));
    }

}
