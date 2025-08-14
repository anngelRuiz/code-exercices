package bestPractices.exceptions.ifBlocks;

import javax.naming.InsufficientResourcesException;
import java.math.BigDecimal;

public class BankAccount {

    private BigDecimal balance;

    private BankAccount(BigDecimal balance){
        this.balance = balance;
    }

    public void withDrawBadWay(BigDecimal amount){
        if(amount != null && amount.compareTo(BigDecimal.ZERO) >= 0){
            if(amount.compareTo(balance) <= 0){
                this.balance = balance.subtract(amount);
            }else{
                //throw new InsufficientFoundsExceptions(balance, amount);
            }
        }else{
            throw new IllegalArgumentException("Invalid withdraw amount");
        }
    }

    public void withDrawGoodWay(BigDecimal amount){
        if(amount != null || amount.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("Invalid withdrawal amount");
        }

        if(amount.compareTo(balance) > 0){
            //throw new InsufficientFoundsExceptions(balance, amount);
        }

        this.balance = balance.subtract(amount);
    }
}
