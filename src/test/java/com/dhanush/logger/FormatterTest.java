package com.dhanush.logger;

import org.junit.jupiter.api.Test;
import java.time.Instant;
import static org.junit.jupiter.api.Assertions.*;

class FormatterTest {
    @Test
    void testSimpleFormatter() {
        SimpleFormatter formatter = new SimpleFormatter();
        LogRecord record = new LogRecord("test.logger", LogLevel.INFO, "Hello, World!", Instant.parse("2026-02-06T12:00:00Z"), "main", null);

        String formatted = formatter.format(record);

        // The timestamp might be in local time, so we check for other parts
        assertTrue(formatted.contains("INFO"));
        assertTrue(formatted.contains("test.logger"));
        assertTrue(formatted.contains("Hello, World!"));
        assertTrue(formatted.contains("[main]"));
    }

    @Test
    void testSimpleFormatterWithThrowable() {
        SimpleFormatter formatter = new SimpleFormatter();
        Exception ex = new RuntimeException("Test exception");
        LogRecord record = new LogRecord("test.logger", LogLevel.ERROR, "Error occurred", Instant.now(), "main", ex);

        String formatted = formatter.format(record);

        assertTrue(formatted.contains("ERROR"));
        assertTrue(formatted.contains("Error occurred"));
        assertTrue(formatted.contains("RuntimeException: Test exception"));
    }
}
