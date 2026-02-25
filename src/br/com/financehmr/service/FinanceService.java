package br.com.financehmr.service;

import br.com.financehmr.model.transaction.Transaction;
import br.com.financehmr.model.transaction.TransactionCategory;
import br.com.financehmr.model.transaction.TransactionType;

import java.util.ArrayList;
import java.util.List;

public class FinanceService {
    private List<Transaction> transactions = new ArrayList<>();

    public void addTransaction(Transaction t) {
        transactions.add(t);
    }

    public ArrayList<Transaction> getTransactions() {
        return new ArrayList<>(transactions);
    }

    public double calculateBalance() {
        double balance = 0;
        for (Transaction t : transactions) {
            balance += (t.getType() == TransactionType.INCOME)
                    ? t.getValue()
                    : -t.getValue();
            }
        return balance;
        }
}
