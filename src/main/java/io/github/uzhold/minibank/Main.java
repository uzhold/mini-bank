package io.github.uzhold.minibank;

import io.github.uzhold.minibank.service.Bank;
import io.github.uzhold.minibank.storage.InMemoryAccountStorage;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank(new InMemoryAccountStorage());
        new ConsoleMenu(bank).run();
    }
}