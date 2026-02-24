package service.impl;

import entity.Transaction;
import entity.Type;
import exceptions.AccountNotFoundException;
import exceptions.InsufficientFundsException;
import exceptions.ValidationException;
import repository.AccountRepo;
import repository.TransactionRepo;
import repository.UserRepo;
import entity.Account;
import entity.User;
import service.BankService;
import util.Validation;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

public class BankServiceImpl implements BankService {

    private final AccountRepo accountRepo = new AccountRepo();
    private final UserRepo userRepo = new UserRepo();
    private final TransactionRepo transactionRepo = new TransactionRepo();

    private final Validation<String> validateName = name -> {
        if (name == null || name.isBlank())
            throw new ValidationException("Invalid name.");
    };

    private final Validation<String> validateEmail = email -> {
        if (!email.contains("@") || email.isBlank())
            throw new ValidationException("Invalid email.");
    };

    private final Validation<String> validateType = type -> {
        if (type == null || !(type.equalsIgnoreCase("SAVINGS") || type.contains("CURRENT")))
            throw new ValidationException("Type must be SAVINGS or CURRENT");
    };

    private final Validation<Double> validateAmount = amount -> {
        if (amount == null || amount <= 0)
            throw new ValidationException("Please enter valid amount");
    };


    @Override
    public String openAccount(String name, String email, String type) {

        validateName.validate(name);
        validateEmail.validate(email);
        validateType.validate(type);

        String userId = UUID.randomUUID().toString();
        User u = new User(userId, name, email);
        userRepo.save(u);

        String accNumber = genAccNumber();
        Account a = new Account(accNumber, type, userId, 0);
        accountRepo.saveAccount(a);

        Transaction t = new Transaction(accNumber, 0, LocalDateTime.now(), Type.CREATED, "Account created");
        transactionRepo.saveTransaction(t);
        return accNumber;
    }

    @Override
    public void deposit(String accNumber, double amt) {

        validateAmount.validate(amt);

        Account a = accountRepo.findByAccNumber(accNumber).orElseThrow(() -> new AccountNotFoundException("Account not found with number " + accNumber));
        a.setBalance(a.getBalance() + amt);

        Transaction t = new Transaction(accNumber, amt, LocalDateTime.now(), Type.DEPOSIT, "Deposited " + amt);
        transactionRepo.saveTransaction(t);

    }

    @Override
    public void withdraw(String accNumber, double amt) {

        validateAmount.validate(amt);

        Account a = accountRepo.findByAccNumber(accNumber).orElseThrow(() -> new AccountNotFoundException("Account not found with number " + accNumber));
        if (a.getBalance() < amt)
            throw new InsufficientFundsException("Not enough funds.");
        a.setBalance(a.getBalance() - amt);

        Transaction t = new Transaction(accNumber, amt, LocalDateTime.now(), Type.WITHDRAW, "Withdrew " + amt);
        transactionRepo.saveTransaction(t);
    }

    @Override
    public void transfer(String from, String to, double amt) {
        if (from.equals(to))
            throw new ValidationException("Cannot transfer to yourself.");

        Account f = accountRepo.findByAccNumber(from).orElseThrow(() -> new AccountNotFoundException("Account not found with number " + from));
        Account t = accountRepo.findByAccNumber(from).orElseThrow(() -> new AccountNotFoundException("Account not found with number " + to));

        validateAmount.validate(amt);
        if (f.getBalance() < amt)
            throw new InsufficientFundsException("Not enough funds.");
        f.setBalance(f.getBalance() - amt);
        t.setBalance(t.getBalance() + amt);

        Transaction tFrom = new Transaction(from, amt, LocalDateTime.now(), Type.TRANSFER_OUT, "Transferred " + amt + " to " + to);
        transactionRepo.saveTransaction(tFrom);
        Transaction tTo = new Transaction(to, amt, LocalDateTime.now(), Type.TRANSFER_IN, "Received " + amt + " from " + from);
        transactionRepo.saveTransaction(tTo);

    }

    @Override
    public List<Transaction> statements(String accNumber) {

        return transactionRepo.getTransactions(accNumber)
                .stream()
                .sorted(Comparator.comparing(Transaction::getTimestamp))
                .toList();
    }

    @Override
    public List<Account> accList() {
        return accountRepo.getAll()
                .stream()
                .sorted(Comparator.comparing(Account::getAccNumber))
                .toList();
    }

    @Override
    public List<Account> searchAcc(String q) {

        String name = (q == null) ? "" : q.toLowerCase();

        return userRepo.findUserByName(name).stream()
                .flatMap(user -> accountRepo.findByUserId(user.getUserId()).stream())
                .sorted(Comparator.comparing(Account::getAccNumber))
                .toList();
    }


    public String genAccNumber() {
        int t = accountRepo.getAll().size() + 1;
        return String.format("AC%06d", t);
    }
}
