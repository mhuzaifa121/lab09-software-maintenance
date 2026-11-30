package com.university.lab.lab8;

import java.util.List;

/** ORIGINAL legacy code, kept only for comparison with the refactored ReportManager. */
public class LegacyReportManager {
    public void generate(String type, List<String> data, boolean sendEmail) {
        String output = "";
        for (int i = 0; i < data.size(); i++) {
            output += data.get(i) + ",";          // Smell 1: String concatenation in a loop
        }
        if (type.equals("PDF")) {                  // Smell 2: NPE if type is null
            System.out.println("Writing PDF: " + output);   // Smell 3: hardcoded conditionals
        } else if (type.equals("CSV")) {
            System.out.println("Writing CSV: " + output);
        }
        if (sendEmail) {
            EmailClient.sendStatic("admin@company.com", output);   // Smell 4: static, untestable dependency
        }
    }
}
