package bestPractices.exceptions;

import java.math.BigDecimal;

public class InsufficientFoundsException extends RuntimeException{

    //good idea not to expose this standar consturctor
    /*public InsufficientFoundsException(String message){
        super(message);
    }*/

    public InsufficientFoundsException(BigDecimal balance, BigDecimal amountToWithdraw){
        super(String.format("balance=%s, amountToWithdraw=%s", balance.toString(), amountToWithdraw.toString()));
    }

    // With this new constructor we force to the programmer to provide more inforamtion to the exception
}
