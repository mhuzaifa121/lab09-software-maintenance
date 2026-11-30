package com.university.lab.lab8;

public class PdfFormatter implements ReportFormatter {
    @Override
    public String format(String joinedData) {
        return "Writing PDF: " + joinedData;
    }
}
