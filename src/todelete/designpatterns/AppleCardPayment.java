package todelete.designpatterns;

import java.math.BigDecimal;
import java.text.MessageFormat;

public class AppleCardPayment implements Payment{

    @Override
    public void pay(BigDecimal amount){
        // logic to pay
        System.out.println(MessageFormat.format("Successfully pay ${0} using Apple card", amount));
    }

}
