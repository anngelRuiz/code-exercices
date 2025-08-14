package todelete.designpatterns;

import java.math.BigDecimal;
import java.text.MessageFormat;

public class CreditCardPayment implements Payment{

    @Override
    public void pay(BigDecimal amount){
        // logic to pay
        System.out.println(MessageFormat.format("Successfully pay ${0} using Credit Card", amount));
    }

}
