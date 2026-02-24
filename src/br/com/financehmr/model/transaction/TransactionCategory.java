package br.com.financehmr.model.transaction;

public enum TransactionCategory {
    SALARY(TransactionType.INCOME),
    EXTRA_INCOME(TransactionType.INCOME),
    EMERGENCY_FUND(TransactionType.INCOME),
    ESSENTIAL(TransactionType.EXPENSE),
    NON_ESSENTIAL(TransactionType.EXPENSE);

    private final TransactionType type;

    TransactionCategory(TransactionType type) {
        this.type = type;
    }

    public TransactionType getType(){
        return type;
    }
}
