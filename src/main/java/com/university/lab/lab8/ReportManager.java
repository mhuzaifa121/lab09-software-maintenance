package com.university.lab.lab8;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Refactored ReportManager.
 *  Smell 1 fixed: String.join instead of += in a loop.
 *  Smell 2 fixed: null type/data rejected up-front (fail fast) instead of a random NPE.
 *  Smell 3 fixed: no PDF/CSV if-else; formatters are looked up from an injected map.
 *  Smell 4 fixed: Notifier is injected via the constructor, so tests can pass a fake.
 */
public class ReportManager {
    private static final String ADMIN_EMAIL = "admin@company.com";

    private final Map<String, ReportFormatter> formatters;
    private final Notifier notifier;

    public ReportManager(Map<String, ReportFormatter> formatters, Notifier notifier) {
        this.formatters = Map.copyOf(Objects.requireNonNull(formatters, "formatters must not be null"));
        this.notifier = Objects.requireNonNull(notifier, "notifier must not be null");
    }

    /**
     * @param type  report type, e.g. "PDF" or "CSV"; must not be null
     * @param data  rows to include; must not be null
     * @return the generated report text
     * @throws NullPointerException     if type or data is null
     * @throws IllegalArgumentException if no formatter is registered for type
     */
    public String generate(String type, List<String> data, boolean sendEmail) {
        Objects.requireNonNull(type, "type must not be null");
        Objects.requireNonNull(data, "data must not be null");

        ReportFormatter formatter = formatters.get(type);
        if (formatter == null) {
            throw new IllegalArgumentException("Unsupported report type: " + type);
        }

        String output = formatter.format(String.join(",", data));
        System.out.println(output);

        if (sendEmail) {
            notifier.notify(ADMIN_EMAIL, output);
        }
        return output;
    }
}
