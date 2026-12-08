package io.github.uzhold.minibank.model;

import java.math.BigDecimal;

public class CreditAccount extends Account {
    private final BigDecimal creditLimit;

    public CreditAccount(String number, Customer owner, BigDecimal creditLimit) {
        if (creditLimit == null || creditLimit.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Credit limit cannot be negative");
        }
        super(number, owner);
        this.creditLimit = creditLimit;
    }

    @Override
    protected BigDecimal availableFunds() {
        return getBalance().add(creditLimit);
    }

    @Override
    public String getTypeName() {
        return "Kredit";
    }

    public BigDecimal getCreditLimit() {
        return creditLimit;
    }
}