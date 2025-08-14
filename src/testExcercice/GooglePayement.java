package testExcercice;

import java.math.BigDecimal;
import java.text.MessageFormat;

public class GooglePayement  implements Payment{

    @Override
    public void pay(BigDecimal amount) {
        System.out.println(MessageFormat.format("Payment using a Google card amount: ${0}", amount));
    }

}
