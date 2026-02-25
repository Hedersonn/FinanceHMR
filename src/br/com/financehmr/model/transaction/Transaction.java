package br.com.financehmr.model.transaction;

public class Transaction {
    private int id;
    private String description;
    private double value;
    private String date;
    private TransactionType type; //income or expense
    private TransactionCategory category; //salary, extra_income, essential, non_essential, emergency_fund

    public Transaction(int id, String description, double value, String date, TransactionType type, TransactionCategory category) {
        this.id = id;
        this.description = description;
        this.value = value;
        this.date = date;
        this.type = type;
        this.category = category;
    }

    public TransactionType getType() {
        return type;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + id +
                ", description='" + description + '\'' +
                ", value=" + value +
                ", date='" + date + '\'' +
                ", type=" + type +
                ", category=" + category +
                '}';
    }

    public double getValue() {
        return value;
    }

    public TransactionCategory getCategory() {
        return category;
    }
}
