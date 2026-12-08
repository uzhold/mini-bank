package io.github.uzhold.minibank;

import io.github.uzhold.minibank.model.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Customer ali = new Customer("Ali Valiyev", LocalDate.of(2000, 5, 10), "AA1234567");

        Account[] accounts = {
                new SavingsAccount("8600-0001", ali, new BigDecimal("0.12")),
                new CreditAccount("8600-0002", ali, new BigDecimal("500"))
        };

        // 1) Polimorfizm: bitta sikl, har biri o'z qoidasi bilan
        for (Account a : accounts) {
            a.deposit(new BigDecimal("1000"));
        }
        accounts[1].withdraw(new BigDecimal("1300"));   // kredit: 1000 + 500 limit

        // 2) Oy oxiri: jamg'armaga foiz qo'shiladi, kreditda hech narsa bo'lmaydi
        for (Account a : accounts) {
            a.onMonthEnd();
            System.out.println(a);
        }

        // 3) Chegaralar
        try {
            accounts[0].withdraw(new BigDecimal("5000"));   // jamg'armada limit yo'q
        } catch (IllegalArgumentException e) {
            System.out.println("Xato: " + e.getMessage());
        }

        try {
            new Customer("Bola", LocalDate.now().minusYears(10), "AB7654321");
        } catch (IllegalArgumentException e) {
            System.out.println("Xato: " + e.getMessage());
        }
    }
}