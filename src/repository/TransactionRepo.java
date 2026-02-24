package repository;

import entity.Transaction;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TransactionRepo {

    private final Map<String, List<Transaction>> transactionsByAcc = new HashMap<>();

    public void saveTransaction(Transaction t) {
        List<Transaction> list = transactionsByAcc.computeIfAbsent(t.getAccNumber(),k -> new ArrayList<>());
        list.add(t);
    }

    public List<Transaction> getTransactions(String accNumber) {
        return new ArrayList<>(transactionsByAcc.get(accNumber));
    }

//    public List<Transaction> getAllTransactions() {
//        return transactionsByAcc;
//    }
}
