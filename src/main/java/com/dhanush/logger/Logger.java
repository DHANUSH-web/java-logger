package com.dhanush.logger;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * The Logger class is used to log messages for a specific system or application component.
 */
public class Logger {
    private final String name;
    private volatile LogLevel level;
    private final List<Appender> appenders = new CopyOnWriteArrayList<>();
    private volatile Logger parent;
    private volatile boolean useParentAppenders = true;

    protected Logger(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setLevel(LogLevel level) {
        this.level = level;
    }

    public LogLevel getLevel() {
        return level;
    }

    public LogLevel getEffectiveLevel() {
        LogLevel currentLevel = level;
        if (currentLevel != null) {
            return currentLevel;
        }
        Logger currentParent = parent;
        if (currentParent != null) {
            return currentParent.getEffectiveLevel();
        }
        return LogLevel.INFO; // Default level
    }

    public void addAppender(Appender appender) {
        appenders.add(appender);
    }

    public List<Appender> getAppenders() {
        return appenders;
    }

    public void setParent(Logger parent) {
        this.parent = parent;
    }

    public Logger getParent() {
        return parent;
    }

    public void setUseParentAppenders(boolean useParentAppenders) {
        this.useParentAppenders = useParentAppenders;
    }

    public void log(LogLevel level, String message) {
        log(new LogRecord(name, level, message));
    }

    public void log(LogLevel level, String message, Throwable throwable) {
        log(new LogRecord(name, level, message, throwable));
    }

    public void trace(String message) { log(LogLevel.TRACE, message); }
    public void debug(String message) { log(LogLevel.DEBUG, message); }
    public void info(String message) { log(LogLevel.INFO, message); }
    public void warn(String message) { log(LogLevel.WARN, message); }
    public void error(String message) { log(LogLevel.ERROR, message); }

    private void log(LogRecord record) {
        if (getEffectiveLevel().isEnabledFor(record.level())) {
            callAppenders(record);
        }
    }

    private void callAppenders(LogRecord record) {
        for (Appender appender : appenders) {
            appender.append(record);
        }
        if (useParentAppenders) {
            Logger currentParent = parent;
            if (currentParent != null) {
                currentParent.callAppenders(record);
            }
        }
    }

    public void close() {
        for (Appender appender : appenders) {
            try {
                appender.close();
            } catch (Exception e) {
                System.err.println("Failed to close appender: " + e.getMessage());
            }
        }
    }
}
