package io.github.uzhold.minibank.exception;

public class AccountNotFoundException extends RuntimeException{
    private final String number;

    public AccountNotFoundException(String number){
        super("Account topilmadi : " + number);
        this.number = number;
    }

    public String getNumber() {
        return number;
    }
}
