package br.com.financehmr.model.transaction;

public enum TransactionType {
    INCOME(1),
    EXPENSE(2);

    private final int CODE;

    TransactionType(int code) {
        this.CODE = code;
    }

    public int getCODE() {
        return CODE;
    }
}
