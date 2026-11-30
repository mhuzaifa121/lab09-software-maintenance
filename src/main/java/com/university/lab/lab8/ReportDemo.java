package com.university.lab.lab8;

import java.util.List;
import java.util.Map;

public class ReportDemo {
    public static void main(String[] args) {
        List<String> data = List.of("alice", "bob", "carol");

        System.out.println("=== LEGACY ReportManager ===");
        new LegacyReportManager().generate("PDF", data, true);

        System.out.println("\n=== REFACTORED ReportManager ===");
        ReportManager manager = new ReportManager(
                Map.of("PDF", new PdfFormatter(), "CSV", new CsvFormatter()),
                new EmailNotifier());
        manager.generate("PDF", data, true);
        manager.generate("CSV", data, false);

        System.out.println("\n=== Null type now fails fast with a clear message ===");
        try {
            manager.generate(null, data, false);
        } catch (NullPointerException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("\n=== Unknown type ===");
        try {
            manager.generate("XML", data, false);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
