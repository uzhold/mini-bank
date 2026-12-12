package io.github.uzhold.minibank.exception;

import java.math.BigDecimal;

public class InsufficientFundsException extends RuntimeException{
private final BigDecimal available;
private final BigDecimal requested;


    public InsufficientFundsException(BigDecimal available, BigDecimal requested) {
        super("Mablag' yetarli emas: mavjud " + available + ", so'ralgan " + requested);
        this.available = available;
        this.requested = requested;
    }

    public BigDecimal getAvailable() {
        return available;
    }

    public BigDecimal getRequested() {
        return requested;
    }
}
