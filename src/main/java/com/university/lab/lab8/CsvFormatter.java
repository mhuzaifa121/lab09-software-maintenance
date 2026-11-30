package com.university.lab.lab8;

public class CsvFormatter implements ReportFormatter {
    @Override
    public String format(String joinedData) {
        return "Writing CSV: " + joinedData;
    }
}
