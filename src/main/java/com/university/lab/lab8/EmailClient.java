package com.university.lab.lab8;

/** Legacy static email helper (hard to test: static + side effects). */
public class EmailClient {
    public static void sendStatic(String to, String body) {
        System.out.println("[EmailClient] Sending email to " + to + ": " + body);
    }
}
