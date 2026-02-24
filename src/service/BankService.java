package service;

import entity.Account;
import entity.Transaction;

import java.util.List;

public interface BankService {

    String openAccount(String name, String email, String type);

    void deposit(String acc, double amt);

    void withdraw(String acc, double amt);

    void transfer(String from,String to, double amt);

    List<Transaction> statements(String acc);

    List<Account> accList();

    List<Account> searchAcc(String name);

}