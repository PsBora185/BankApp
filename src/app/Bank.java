package app;

import exceptions.AccountNotFoundException;
import exceptions.InsufficientFundsException;
import exceptions.ValidationException;
import service.BankService;
import service.impl.BankServiceImpl;

import java.util.Scanner;

public class Bank {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;
        BankService bankService = new BankServiceImpl();

        System.out.println("\n=== WELCOME TO THE BANK ===\n");
        while (running) {
            System.out.println("""
                    1: Open Account
                    2: Deposit
                    3: Withdraw
                    4: Transfer
                    5: Account Statement
                    6: List Accounts
                    7: Search Bank Accounts (by customer name)
                    0: Exit
                    """);

            String choice;
            System.out.print("Enter Choice : ");
            choice = sc.next().trim();

            switch (choice) {
                case "0" -> running = false;
                case "1" -> newAccount(sc, bankService);
                case "2" -> deposit(sc, bankService);
                case "3" -> withdraw(sc, bankService);
                case "4" -> transfer(sc, bankService);
                case "5" -> statements(sc, bankService);
                case "6" -> listAccounts(sc, bankService);
                case "7" -> searchAccount(sc, bankService);
                default -> System.out.println();
            }
        }
    }

    private static void newAccount(Scanner sc, BankService bankService) {
        System.out.print("Enter your email : ");
        String email = sc.next().trim();
        System.out.print("Enter your name : ");
        String name = sc.next().trim();
        System.out.print("Enter account type (SAVINGS/CURRENT) : ");
        String type = sc.next().trim();
        System.out.print("Enter initial deposit (Optional or 0) : ");
        String amt = sc.next().trim();
        if (amt.isBlank()) amt = "0";
        double initial = Double.parseDouble(amt);

        String accNumber = bankService.openAccount(name, email, type);
        if (initial > 0)
            bankService.deposit(accNumber, initial);
        System.out.println("Account created. Your Account Number is " + accNumber);
    }

    private static void deposit(Scanner sc, BankService bankService) {
        System.out.print("Enter account number : ");
        String acc = sc.next().trim();
        System.out.print("Enter amount : ");
        double amt = Double.parseDouble(sc.next().trim());

        try {
            bankService.deposit(acc, amt);
            System.out.println("Deposited " + amt);
        } catch (ValidationException | AccountNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void withdraw(Scanner sc, BankService bankService) {
        System.out.print("Enter account number : ");
        String acc = sc.next().trim();
        System.out.print("Enter amount : ");
        double amt = Double.parseDouble(sc.next().trim());

        try {
            bankService.withdraw(acc, amt);
            System.out.println("Withdrew " + amt);
        } catch (ValidationException | AccountNotFoundException | InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void transfer(Scanner sc, BankService bankService) {
        System.out.print("Enter your account number : ");
        String from = sc.next().trim();
        System.out.print("Enter account number to transfer : ");
        String to = sc.next().trim();
        System.out.print("Enter amount : ");
        double amt = Double.parseDouble(sc.next().trim());

        try {
            bankService.transfer(from, to, amt);
            System.out.println();
        } catch (ValidationException | AccountNotFoundException | InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void statements(Scanner sc, BankService bankService) {
        System.out.print("Enter account number : ");
        String acc = sc.next().trim();

        bankService.statements(acc)
                .forEach(System.out::println);
    }

    private static void listAccounts(Scanner sc, BankService bankService) {
        bankService.accList()
                .forEach(System.out::println);
    }

    private static void searchAccount(Scanner sc, BankService bankService) {
        System.out.print("Enter name : ");
        String name = sc.next().trim();

        bankService.searchAcc(name)
                .forEach(System.out::println);
    }
}
