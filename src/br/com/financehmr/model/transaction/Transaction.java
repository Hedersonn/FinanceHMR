package br.com.financehmr.model.transaction;

public class Transaction {
    private int id;
    private String description;
    private double value;
    private String date;
    private TransactionType type; //income or expense
    private TransactionCategory category; //salary, extra_income, essential, non_essential, emergency_fund
}
