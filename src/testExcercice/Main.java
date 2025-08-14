package testExcercice;



import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) throws ClassNotFoundException {
        try{
            Payment payment = PaymentsFactory.create(PaymentsMethod.PAYPAL_PAYMENT);
            payment = PaymentsFactory.create(PaymentsMethod.GOOGLE_PAYMENT);
            payment.pay(new BigDecimal("1.0"));
        }catch(Exception e){
            e.printStackTrace();
        }
    }

}
