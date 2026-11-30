package com.university.lab.lab8;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

public class ReportManagerTest {

    /** Hand-written fake: records calls instead of sending real email. */
    static class RecordingNotifier implements Notifier {
        final List<String> messages = new ArrayList<>();
        String lastRecipient;
        @Override
        public void notify(String recipient, String message) {
            lastRecipient = recipient;
            messages.add(message);
        }
    }

    private RecordingNotifier notifier;
    private ReportManager manager;

    @BeforeEach
    void setUp() {
        notifier = new RecordingNotifier();
        manager = new ReportManager(
                Map.of("PDF", new PdfFormatter(), "CSV", new CsvFormatter()), notifier);
    }

    @Test
    void generatesPdfReport() {
        assertEquals("Writing PDF: a,b,c", manager.generate("PDF", List.of("a", "b", "c"), false));
    }

    @Test
    void generatesCsvReport() {
        assertEquals("Writing CSV: a,b", manager.generate("CSV", List.of("a", "b"), false));
    }

    @Test
    void sendsNotificationWhenRequested() {
        manager.generate("PDF", List.of("a"), true);
        assertEquals(1, notifier.messages.size());
        assertEquals("admin@company.com", notifier.lastRecipient);
    }

    @Test
    void doesNotNotifyWhenNotRequested() {
        manager.generate("PDF", List.of("a"), false);
        assertTrue(notifier.messages.isEmpty());
    }

    @Test
    void nullTypeFailsFast() {
        assertThrows(NullPointerException.class, () -> manager.generate(null, List.of("a"), false));
    }

    @Test
    void unknownTypeRejected() {
        assertThrows(IllegalArgumentException.class, () -> manager.generate("XML", List.of("a"), false));
    }
}
