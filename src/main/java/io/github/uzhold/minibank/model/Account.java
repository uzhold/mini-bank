package io.github.uzhold.minibank.model;

import io.github.uzhold.minibank.exception.InsufficientFundsException;

import java.math.BigDecimal;
import java.util.Objects;

public abstract class Account {
    private final String number;
    private final Customer owner;
    private BigDecimal balance;


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Account account = (Account) o;
        return Objects.equals(number, account.number);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(number);
    }

    protected Account(String number, Customer owner) {
        if (number == null || number.isBlank()) {
            throw new IllegalArgumentException("Number cannot be empty");
        }
        if (owner == null) {
            throw new IllegalArgumentException("Owner cannot be null");
        }
        balance = BigDecimal.ZERO;
        this.number = number;
        this.owner = owner;
    }


    public String getNumber() {
        return number;
    }

    public Customer getOwner() {
        return owner;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void deposit(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        balance = balance.add(amount);
    }
    protected BigDecimal availableFunds(){
        return balance;
    }

    public void withdraw(BigDecimal amount){
        if(amount == null || amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("amount must be positive");
        }
        if(amount.compareTo(availableFunds()) > 0){
            throw new InsufficientFundsException(availableFunds(), amount);
        }
        balance = balance.subtract(amount);
    }
    public abstract String getTypeName();
    public void onMonthEnd(){

    }

    @Override
    public String toString() {
        return getTypeName() + " hisob " + number
                + " | Egasi: " + owner.getFullName()
                + " | Balans: " + balance;
    }
}

