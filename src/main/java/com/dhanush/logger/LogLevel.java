package com.dhanush.logger;

/**
 * Defines the logging levels.
 */
public enum LogLevel {
    TRACE(100),
    DEBUG(200),
    INFO(300),
    WARN(400),
    ERROR(500),
    OFF(Integer.MAX_VALUE);

    private final int value;

    LogLevel(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    /**
     * Checks if this level is enabled for the given level.
     * @param other the level to check against
     * @return true if enabled, false otherwise
     */
    public boolean isEnabledFor(LogLevel other) {
        return this.value <= other.value;
    }
}
