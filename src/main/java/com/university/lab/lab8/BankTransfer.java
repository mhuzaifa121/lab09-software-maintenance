package com.university.lab.lab8;

import java.math.BigDecimal;
import java.util.Objects;

/** Immutable, always-valid domain object. Invalid instances can never exist. */
public record BankTransfer(String fromAccount, String toAccount, BigDecimal amount) {

    public BankTransfer {
        Objects.requireNonNull(fromAccount, "fromAccount must not be null");
        Objects.requireNonNull(toAccount, "toAccount must not be null");
        Objects.requireNonNull(amount, "amount must not be null");
        if (amount.signum() <= 0) {
            throw new IllegalArgumentException("amount must be strictly positive, but was: " + amount);
        }
    }
}
