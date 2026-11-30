package com.university.lab.lab8;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

public class PaymentProcessorTest {

    private String capture(Runnable action) {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer));
        try {
            action.run();
        } finally {
            System.setOut(original);
        }
        return buffer.toString();
    }

    @Test
    void tagsLogsWithTraceIdAndClearsContext() {
        String out = capture(() -> new PaymentProcessor().charge("TX-1", 10.0));
        assertTrue(out.contains("[TraceID: TX-1] Processing payment..."));
        assertTrue(out.contains("Context Cleared"));
        assertNull(TraceContext.get());
    }

    @Test
    void contextIsClearedEvenWhenChargeFails() {
        capture(() -> assertThrows(IllegalArgumentException.class,
                () -> new PaymentProcessor().charge("TX-2", -1)));
        assertNull(TraceContext.get());
    }
}
