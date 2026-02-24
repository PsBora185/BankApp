package entity;

import java.time.LocalDateTime;
import java.util.UUID;

public class Transaction {

    private String id;
    private String accNumber;
    private double amount;
    private LocalDateTime timestamp;
    private String note;
    private Type type;

    public Transaction(String accNumber, double amount, LocalDateTime timestamp, Type type, String note) {
        this.id = UUID.randomUUID().toString();
        this.accNumber = accNumber;
        this.amount = amount;
        this.note = note;
        this.timestamp = timestamp;
        this.type = type;
    }

    public String getAccNumber() {
        return accNumber;
    }

    public void setAccNumber(String accNumber) {
        this.accNumber = accNumber;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getId() {
        return id;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public double getAmount() {
        return amount;
    }

    public String getNote() {
        return note;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public Type getType() {
        return type;
    }

    @Override
    public String toString() {
        return timestamp.toString() + " " + note;
    }
}
