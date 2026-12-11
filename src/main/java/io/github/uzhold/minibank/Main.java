package io.github.uzhold.minibank;

import io.github.uzhold.minibank.service.Bank;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        new ConsoleMenu(bank).run();
    }
}