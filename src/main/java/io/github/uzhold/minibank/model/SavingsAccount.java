package io.github.uzhold.minibank.model;

import java.math.BigDecimal;

public class SavingsAccount extends Account{
    private final BigDecimal interestRate;

    public SavingsAccount(String number, Customer owner, BigDecimal interestRate) {
        if(interestRate == null || interestRate.compareTo(BigDecimal.ZERO) <0){
            throw new IllegalArgumentException("InterestRate must be positive");
        }
        super(number, owner);
        this.interestRate = interestRate;
    }

    public void addInterest(){
        if(getBalance().multiply(interestRate).compareTo(BigDecimal.ZERO) > 0){
                deposit(getBalance().multiply(interestRate));
        }
    }
    @Override
    public String getTypeName() {
        return "Jamg'arma";
    }
    @Override
    public void onMonthEnd(){
        addInterest();
    }
}
