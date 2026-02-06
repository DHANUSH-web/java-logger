package com.dhanush.logger;

import java.time.Instant;

/**
 * Represents a single log entry.
 */
public record LogRecord(
    String loggerName,
    LogLevel level,
    String message,
    Instant timestamp,
    String threadName,
    Throwable throwable
) {
    public LogRecord(String loggerName, LogLevel level, String message) {
        this(loggerName, level, message, Instant.now(), Thread.currentThread().getName(), null);
    }

    public LogRecord(String loggerName, LogLevel level, String message, Throwable throwable) {
        this(loggerName, level, message, Instant.now(), Thread.currentThread().getName(), throwable);
    }
}
