package com.university.lab.lab8;

import java.math.BigDecimal;

public class BankTransferDemo {
    public static void main(String[] args) {
        System.out.println("=== Valid transfer ===");
        BankTransfer ok = new BankTransfer("ACC-001", "ACC-002", new BigDecimal("250.00"));
        System.out.println(ok);

        System.out.println("\n=== Negative amount ===");
        try {
            new BankTransfer("ACC-001", "ACC-002", new BigDecimal("-50"));
        } catch (RuntimeException e) {
            e.printStackTrace(System.out);
        }

        System.out.println("\n=== Zero amount ===");
        try {
            new BankTransfer("ACC-001", "ACC-002", BigDecimal.ZERO);
        } catch (RuntimeException e) {
            e.printStackTrace(System.out);
        }

        System.out.println("\n=== Null account ===");
        try {
            new BankTransfer(null, "ACC-002", new BigDecimal("10"));
        } catch (RuntimeException e) {
            e.printStackTrace(System.out);
        }
    }
}
