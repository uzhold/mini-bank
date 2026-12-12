package io.github.uzhold.minibank.storage;

import io.github.uzhold.minibank.exception.AccountNotFoundException;
import io.github.uzhold.minibank.model.Account;

import java.util.Arrays;

public class InMemoryAccountStorage implements AccountStorage {

    private final Account[] accounts = new Account[100];
    private int accountCount = 0;


    @Override
    public void save(Account account) {
        if (accountCount == accounts.length) {
            throw new IllegalStateException("Saqlash joyi to'lgan");
        }
        accounts[accountCount++] = account;

    }

    @Override
    public Account findByNumber(String number) {
        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].getNumber().equals(number)) {
                return accounts[i];
            }
        }
        throw new AccountNotFoundException(number);
    }

    @Override
    public Account[] findAll() {
        return Arrays.copyOf(accounts, accountCount);
    }
}
