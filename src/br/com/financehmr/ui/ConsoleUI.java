package br.com.financehmr.ui;

import br.com.financehmr.model.transaction.TransactionCategory;
import br.com.financehmr.model.transaction.TransactionType;

import javax.naming.directory.BasicAttribute;
import java.awt.font.TransformAttribute;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    public static void selectFunction(int num) {
        System.out.println("1. Add Transaction\n" +
                "2. Edit Transaction\n" +
                "3. List Transactions\n" +
                "4. Remove Transaction");
    }
    public static TransactionType selectType() {
        System.out.println("1. INCOME\n" +
                "2. EXPENSE");
        Scanner sc = new Scanner(System.in);
        int codeType = sc.nextInt();

        switch (codeType) {
            case 1:
                return TransactionType.INCOME;
            case 2:
                return TransactionType.EXPENSE;
            default:
                throw new IllegalStateException("Unexpected value: " + codeType);
        }
    }

    public static void showCategory(TransactionType t) {
        int i = 1;
        if (t.getCODE() == 1) {
            System.out.println("INCOME");
        } else {
            System.out.println("EXPENSE");
        }

        for (TransactionCategory c : TransactionCategory.values()){
            if (c.getType() == t) {
                System.out.println(i + ". " + c.toString().replace("_", " "));
                i++;
            }
        }
    }

    public static void showItems() {
        List<String> items = new ArrayList<>();
        items.add("Set Transaction");
        items.add("Edit Transaction");
        items.add("List Item");
        items.add("Remove Transactions");
    }
}
