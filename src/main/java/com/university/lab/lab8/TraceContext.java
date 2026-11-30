package com.university.lab.lab8;

/** Tiny stand-in for SLF4J's MDC: a per-thread key/value holder. */
public final class TraceContext {
    private static final ThreadLocal<String> TRACE_ID = new ThreadLocal<>();

    private TraceContext() {}

    public static void put(String traceId) { TRACE_ID.set(traceId); }
    public static String get()             { return TRACE_ID.get(); }
    public static void clear()             { TRACE_ID.remove(); }
}
