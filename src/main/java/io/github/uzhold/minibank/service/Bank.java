package io.github.uzhold.minibank.service;

import io.github.uzhold.minibank.model.Account;
import io.github.uzhold.minibank.model.CreditAccount;
import io.github.uzhold.minibank.model.Customer;
import io.github.uzhold.minibank.model.SavingsAccount;
import io.github.uzhold.minibank.storage.AccountStorage;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Locale;

public class Bank {
    private final AccountStorage storage;

    public Bank(AccountStorage storage) {
        this.storage = storage;
    }

    public Account openSavings(Customer owner, BigDecimal rate) {
        Account account = new SavingsAccount(nextNumber(), owner, rate);
        storage.save(account);
        return account;
    }

    public Account openCredit(Customer owner, BigDecimal limit) {
        Account account = new CreditAccount(nextNumber(), owner, limit);
        storage.save(account);
        return account;
    }

    public Account findAccount(String number) {
        return storage.findByNumber(number);
    }

    public Account[] searchByOwnerName(String query) {
        String q = query.toLowerCase(Locale.ROOT);
        Account[] all = storage.findAll();
        Account[] result = new Account[all.length];
        int found = 0;
        for (Account account : all) {
            String name = account.getOwner().getFullName().toLowerCase(Locale.ROOT);
            if (name.contains(q)) {
                result[found++] = account;
            }
        }
        return Arrays.copyOf(result, found);
    }

    public Account[] getAllAccounts() {
        return storage.findAll();
    }

    public BigDecimal totalBalance() {
        BigDecimal total = BigDecimal.ZERO;
        for (Account account : storage.findAll()) {
            total = total.add(account.getBalance());
        }
        return total;
    }

    private String nextNumber() {
        return String.format("8600-%04d", storage.findAll().length + 1);
    }
}