package com.university.lab.lab8;

/** Abstraction over "sending a notification" so it can be injected and faked in tests. */
public interface Notifier {
    void notify(String recipient, String message);
}
