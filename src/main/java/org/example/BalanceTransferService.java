package org.example;

import java.math.BigDecimal;

class BalanceTransferService {
    void transfer(Account from, Account to, BigDecimal amount) throws InsufficentMoneyOnAccountExecption {
        // Validaton
        if(from == null){
            throw new IllegalArgumentException("From account cannot be null");
        }
        if(to == null){
            throw new IllegalArgumentException("To account cannot be null");
        }
        if(amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Transfer amount should be positive");
        }
        if(from.equals(to)){
            throw new IllegalArgumentException("Transfer should not be sent to the same account");
        }
        from.debit(amount);
        to.credit(amount);
    }
}
