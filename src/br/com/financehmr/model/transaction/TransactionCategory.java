package br.com.financehmr.model.transaction;

public enum TransactionCategory {
    SALARY(1),
    EXTRA_INCOME(2),
    ESSENTIAL(3),
    NON_ESSENTIAL(4),
    EMERGENCY_FUND(5);

    private int CODE;

    TransactionCategory(int code) {
        this.CODE = code;
    }

    public int getCODE(){
        return CODE;
    }
}
