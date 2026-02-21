package br.com.financehmr.service;

import br.com.financehmr.model.transaction.Transaction;

import java.util.ArrayList;

public class FinanceService {
    private ArrayList<Transaction> transactions = new ArrayList<>();
    public void addTransaction(Transaction t) {
        transactions.add(t);
    }

    public ArrayList<Transaction> getTransactions() {
        return new ArrayList<>(transactions);
    }
}
