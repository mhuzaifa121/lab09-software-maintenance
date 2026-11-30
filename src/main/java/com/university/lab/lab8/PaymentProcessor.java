package com.university.lab.lab8;

public class PaymentProcessor {

    /**
     * Charges the given amount, tagging every log line with the transaction's trace id.
     * The context is ALWAYS cleared in finally, even if charging fails, so the id
     * can never leak onto whatever request the pooled thread handles next.
     */
    public void charge(String txId, double amount) {
        TraceContext.put(txId);                       // like MDC.put("traceId", txId)
        try {
            System.out.println("[TraceID: " + TraceContext.get() + "] Processing payment...");
            if (amount <= 0) {
                throw new IllegalArgumentException("amount must be positive: " + amount);
            }
            System.out.println("[TraceID: " + TraceContext.get() + "] Charged " + amount + " successfully");
        } finally {
            System.out.println("[TraceID: " + TraceContext.get() + "] Context Cleared");
            TraceContext.clear();                     // like MDC.clear()
        }
    }

    public static void main(String[] args) {
        PaymentProcessor p = new PaymentProcessor();
        p.charge("TX-1001", 99.99);
        try {
            p.charge("TX-1002", -5);
        } catch (IllegalArgumentException e) {
            System.out.println("Failure handled: " + e.getMessage());
        }
        System.out.println("Trace id after calls: " + TraceContext.get());
    }
}
