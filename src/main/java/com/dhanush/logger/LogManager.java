package com.dhanush.logger;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Manages loggers and their hierarchy.
 */
public class LogManager {
    private static final LogManager INSTANCE = new LogManager();
    private final Map<String, Logger> loggers = new ConcurrentHashMap<>();
    private final Logger rootLogger;

    private LogManager() {
        rootLogger = new Logger("");
        rootLogger.setLevel(LogLevel.INFO);
        rootLogger.addAppender(new ConsoleAppender());
        loggers.put("", rootLogger);
    }

    public static LogManager getInstance() {
        return INSTANCE;
    }

    public Logger getLogger(String name) {
        if (name == null || name.isEmpty()) {
            return rootLogger;
        }

        Logger logger = loggers.get(name);
        if (logger != null) {
            return logger;
        }

        // Iteratively ensure all parents exist to avoid recursive computeIfAbsent
        String[] parts = name.split("\\.");
        StringBuilder currentName = new StringBuilder();
        Logger lastLogger = rootLogger;
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) {
                currentName.append(".");
            }
            currentName.append(parts[i]);
            String n = currentName.toString();

            final Logger parent = lastLogger;
            lastLogger = loggers.computeIfAbsent(n, k -> {
                Logger l = new Logger(k);
                l.setParent(parent);
                return l;
            });
        }
        return lastLogger;
    }

    public Logger getLogger(Class<?> clazz) {
        return getLogger(clazz.getName());
    }

    /**
     * Shuts down the log manager and closes all appenders.
     */
    public void shutdown() {
        for (Logger logger : loggers.values()) {
            logger.close();
        }
    }
}
