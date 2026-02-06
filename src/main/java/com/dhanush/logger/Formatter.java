package com.dhanush.logger;

/**
 * Interface for formatting LogRecords.
 */
public interface Formatter {
    /**
     * Formats a LogRecord into a string.
     * @param record the record to format
     * @return the formatted string
     */
    String format(LogRecord record);
}
