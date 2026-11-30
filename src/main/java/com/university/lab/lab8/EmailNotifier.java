package com.university.lab.lab8;

/** Production Notifier that delegates to the legacy EmailClient. */
public class EmailNotifier implements Notifier {
    @Override
    public void notify(String recipient, String message) {
        EmailClient.sendStatic(recipient, message);
    }
}
