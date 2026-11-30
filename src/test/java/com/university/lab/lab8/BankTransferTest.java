package com.university.lab.lab8;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

public class BankTransferTest {

    @Test
    void validTransferIsCreated() {
        BankTransfer t = new BankTransfer("A", "B", new BigDecimal("10.50"));
        assertEquals("A", t.fromAccount());
        assertEquals(new BigDecimal("10.50"), t.amount());
    }

    @Test
    void negativeAmountRejected() {
        assertThrows(IllegalArgumentException.class, () -> new BankTransfer("A", "B", new BigDecimal("-1")));
    }

    @Test
    void zeroAmountRejected() {
        assertThrows(IllegalArgumentException.class, () -> new BankTransfer("A", "B", BigDecimal.ZERO));
    }

    @Test
    void nullAccountRejected() {
        assertThrows(NullPointerException.class, () -> new BankTransfer(null, "B", BigDecimal.TEN));
        assertThrows(NullPointerException.class, () -> new BankTransfer("A", null, BigDecimal.TEN));
    }

    @Test
    void nullAmountRejected() {
        assertThrows(NullPointerException.class, () -> new BankTransfer("A", "B", null));
    }
}
