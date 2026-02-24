package br.com.financehmr.ui;

import br.com.financehmr.model.transaction.TransactionCategory;
import br.com.financehmr.model.transaction.TransactionType;

import java.awt.font.TransformAttribute;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ConsoleUI {

    public static void showCategory(TransactionType t) {
        int i = 1;
        if (t.getCODE() == 1) {
            System.out.println("Income");
        } else {
            System.out.println("Expense");
        }

        for (TransactionCategory c : TransactionCategory.values()){
            if (c.getType() == t) {
                System.out.println(i + ". " + c.toString().replace("_", " "));
                i++;
            }
        }
    }
}
