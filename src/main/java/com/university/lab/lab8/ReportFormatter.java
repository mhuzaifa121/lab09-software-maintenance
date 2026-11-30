package com.university.lab.lab8;

/** Strategy for formatting report output. New formats = new class, no edits to ReportManager. */
public interface ReportFormatter {
    String format(String joinedData);
}
