package io.github.uzhold.minibank.service;

import io.github.uzhold.minibank.model.Account;
import io.github.uzhold.minibank.model.CreditAccount;
import io.github.uzhold.minibank.model.Customer;
import io.github.uzhold.minibank.model.SavingsAccount;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Locale;

public class Bank {
    private final Account[] accounts = new Account[100];
    private int accountCount = 0;

    public Account openSavings(Customer owner, BigDecimal rate) {
        String number = nextNumber();
        return add(new SavingsAccount(number, owner, rate));
    }

    public Account openCredit(Customer owner, BigDecimal limit) {
        String number = nextNumber();
        return add(new CreditAccount(number, owner, limit));
    }

    public Account findAccount(String number) {
        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].getNumber().equals(number)) {
                return accounts[i];
            }
        }
        throw new IllegalArgumentException("Hisob topilmadi: " + number);
    }

    public Account[] searchByOwnerName(String query) {
        String q = query.toLowerCase(Locale.ROOT);
        Account[] result = new Account[accountCount];
        int found = 0;
        for (int i = 0; i < accountCount; i++) {
            String name = accounts[i].getOwner().getFullName().toLowerCase(Locale.ROOT);
            if (name.contains(q)) {
                result[found++] = accounts[i];
            }
        }
        return Arrays.copyOf(result, found);
    }

    public Account[] getAllAccounts() {
        return Arrays.copyOf(accounts, accountCount);
    }

    public BigDecimal totalBalance() {
        BigDecimal total = BigDecimal.ZERO;
        for (int i = 0; i < accountCount; i++) {
            total = total.add(accounts[i].getBalance());
        }
        return total;
    }

    private String nextNumber() {
        if (accountCount == accounts.length) {
            throw new IllegalStateException("Bank to'lgan, yangi hisob ochib bo'lmaydi");
        }
        return String.format("8600-%04d", accountCount + 1);
    }

    private Account add(Account account) {
        accounts[accountCount++] = account;
        return account;
    }
}