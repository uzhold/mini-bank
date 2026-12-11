package io.github.uzhold.minibank.storage;

import io.github.uzhold.minibank.model.Account;

public interface AccountStorage {
     void save(Account account);
     Account findByNumber(String number);
     Account[] findAll();
}
