package entity;

public class Account {
    private final String accNumber;
    private String accType;
    private double balance;
    private String accUser;

    public Account(String accNumber, String accType, String accUser, double balance) {
        this.accNumber = accNumber;
        this.accType = accType;
        this.accUser = accUser;
        this.balance = balance;
    }

    public String getAccNumber() {
        return accNumber;
    }

    public String getAccType() {
        return accType;
    }

    public void setAccType(String accType) {
        this.accType = accType;
    }

    public String getAccUser() {
        return accUser;
    }

    public void setAccUser(String accUser) {
        this.accUser = accUser;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return accNumber+" | "+accType+" | "+balance;
    }
}
