package com.dhanush.logger;

/**
 * Interface for log destinations.
 */
public interface Appender extends AutoCloseable {
    /**
     * Appends a log record to the destination.
     * @param record the record to append
     */
    void append(LogRecord record);

    /**
     * Sets the formatter for this appender.
     * @param formatter the formatter to use
     */
    void setFormatter(Formatter formatter);

    /**
     * Gets the formatter for this appender.
     * @return the formatter
     */
    Formatter getFormatter();

    @Override
    default void close() throws Exception {
        // Default implementation does nothing
    }
}
