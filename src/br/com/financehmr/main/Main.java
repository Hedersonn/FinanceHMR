package br.com.financehmr.main;

import br.com.financehmr.model.transaction.Transaction;
import br.com.financehmr.model.transaction.TransactionCategory;
import br.com.financehmr.model.transaction.TransactionType;
import br.com.financehmr.service.FinanceService;
import br.com.financehmr.ui.ConsoleUI;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        FinanceService financeService = new FinanceService();
        ConsoleUI consoleUI = new ConsoleUI();
        Scanner sc = new Scanner(System.in);

        Transaction transaction = new Transaction(1, "Phone", 5000, "2/21/2026", TransactionType.EXPENSE, TransactionCategory.ESSENTIAL);
        financeService.addTransaction(transaction);
        transaction = new Transaction(2, "Notebook", 12000, "2/21/2026", TransactionType.EXPENSE, TransactionCategory.NON_ESSENTIAL);
        financeService.addTransaction(transaction);
        transaction = new Transaction(3, "Salary", 20000, "2/25/2026", TransactionType.INCOME, TransactionCategory.SALARY);
        financeService.addTransaction(transaction);

        List<Transaction> transactions = financeService.getTransactions();

        System.out.println(transactions);
        TransactionType type = ConsoleUI.selectType();

        ConsoleUI.showCategory(type);
        System.out.println(financeService.calculateBalance());


    }
}
