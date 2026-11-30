# Lab Task 08 – Software Maintenance

**Course:** Software Construction — 5th Semester Software Engineering
**Instructor:** Engr. Rizwan Shah
**Date:** 10 Nov 2026

## Objective

Practice identifying code smells, refactoring legacy logic into maintainable patterns,
and implementing diagnostic observability features.

## Tasks Implemented

All code is in `src/main/java/com/university/lab/lab8/`, tests in `src/test/java/com/university/lab/lab8/`.

### Task 1 – Refactoring Legacy Code (Smell Removal)
`LegacyReportManager` is the original code with the 4 smells marked in comments. `ReportManager` is the refactored version:

| # | Smell | Fix |
|---|---|---|
| 1 | `String +=` inside a loop | `String.join(",", data)` |
| 2 | `type.equals(...)` throws NPE when `type` is null | `Objects.requireNonNull(type, ...)` – fails fast with a clear message |
| 3 | Hardcoded PDF/CSV if-else chain | `ReportFormatter` interface with `PdfFormatter` / `CsvFormatter`, looked up from an injected map (open for extension, no edits needed to add a format) |
| 4 | Static, untestable `EmailClient.sendStatic` | `Notifier` interface injected through the constructor; `EmailNotifier` is the production implementation, tests pass a fake |

Note: `String.join` does not leave the trailing comma the legacy loop produced, and `generate` now returns the report text so it can be asserted in tests.

### Task 2 – Fail-Fast and Immutable Boundaries
`BankTransfer` is a Java `record` (`fromAccount`, `toAccount`, `amount` as `BigDecimal`). Its compact constructor uses
`Objects.requireNonNull` for all three fields and throws `IllegalArgumentException` unless `amount > 0`.
`BankTransferDemo` triggers the negative amount, zero amount and null account cases and prints each stack trace.

### Task 3 – Structured Tracing (SLF4J MDC simulation)
`PaymentProcessor.charge(txId, amount)` puts the trace id into `TraceContext` (a `ThreadLocal`, mimicking `MDC.put`),
prints `[TraceID: <txId>] Processing payment...`, and clears the context in a `finally` block
(`Context Cleared`, like `MDC.clear()`) so the id cannot leak to the next request on a pooled thread, even when
charging fails.

### Task 4 – The Automated Quality Gate (JUnit 5)
`OrderService` + `VipDiscount` with `OrderServiceTest`, which contains
`calculateTotal_appliesVipDiscount_withoutTouchingDatabase()` using Arrange-Act-Assert and an in-memory `VipDiscount`.
JUnit 5 is added in `pom.xml`.
(The lab PDF did not include the manual's `OrderService` source, so a minimal equivalent was written for this lab.)

Additional test classes: `ReportManagerTest`, `BankTransferTest`, `PaymentProcessorTest`.

## How to Run

### NetBeans
1. File → Open Project → select this folder (it contains `pom.xml`).
2. Right-click a class under *Source Packages* → **Run File**
   (`ReportDemo`, `BankTransferDemo`, `PaymentProcessor` have `main` methods).
3. Right-click the project → **Test** to run all JUnit tests, or right-click a test class → **Test File**.

### Command line
```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.university.lab.lab8.ReportDemo"
mvn exec:java -Dexec.mainClass="com.university.lab.lab8.BankTransferDemo"
mvn exec:java -Dexec.mainClass="com.university.lab.lab8.PaymentProcessor"
mvn test
```

## Reflection

Correlation (trace) IDs are vital in an enterprise environment because a single user action usually passes through many
threads, services and log files, and the logs of thousands of concurrent requests are interleaved. Without a shared ID on
every log line, it is nearly impossible to tell which "Processing payment..." line belongs to which failed request. With
one, an engineer can filter all logs for a single ID and reconstruct the complete path of one transaction, find where it
failed, and do so without guessing from timestamps. Clearing the context in a `finally` block matters just as much: threads
are pooled and reused, so a stale ID would tag the next request's logs with the wrong transaction and send debugging in the
wrong direction. Refactoring was the other lesson: injecting `Notifier` and `ReportFormatter` made the class testable with a
simple fake, and fail-fast guard clauses in `BankTransfer` mean an invalid object can never exist to cause a hard-to-trace
bug later. One challenge was that the manual's `OrderService` was not provided, so I wrote a minimal version; in future I
would also add more edge-case tests (empty lists, very large amounts) and use the real SLF4J/Logback MDC instead of a simulation.
