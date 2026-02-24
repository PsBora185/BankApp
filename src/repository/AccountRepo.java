package repository;

import entity.Account;
import entity.User;

import java.util.*;

public class AccountRepo {
    private final Map<String, Account> accounts = new HashMap<>();

    public void saveAccount(Account a) {
        accounts.put(a.getAccNumber(), a);
    }

    public Optional<Account> findByAccNumber(String accNumber) {
        return Optional.ofNullable(accounts.get(accNumber));
    }

    public Optional<Account> findByUserId(String userId) {
        List<Account> accounts = getAll();

        return accounts.stream().filter(a -> a.getAccUser().equals(userId)).findFirst();
    }

    public List<Account> getAll() {
        return new ArrayList<>(accounts.values());
    }
}
