package com.dhanush.logger;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * An appender that writes logs to a file.
 * This implementation keeps the file open for performance.
 */
public class FileAppender implements Appender {
    private Formatter formatter = new SimpleFormatter();
    private final String fileName;
    private final boolean append;
    private PrintWriter writer;
    private boolean initialized = false;

    public FileAppender(String fileName) {
        this(fileName, true);
    }

    public FileAppender(String fileName, boolean append) {
        this.fileName = fileName;
        this.append = append;
    }

    private synchronized void ensureInitialized() {
        if (!initialized) {
            try {
                writer = new PrintWriter(new BufferedWriter(new FileWriter(fileName, append)), true);
                initialized = true;
            } catch (IOException e) {
                System.err.println("Failed to open log file: " + fileName);
                e.printStackTrace();
            }
        }
    }

    @Override
    public void append(LogRecord record) {
        ensureInitialized();
        if (writer != null) {
            String formatted = formatter.format(record);
            synchronized (this) {
                writer.print(formatted);
            }
        }
    }

    @Override
    public void setFormatter(Formatter formatter) {
        this.formatter = formatter;
    }

    @Override
    public Formatter getFormatter() {
        return formatter;
    }

    @Override
    public synchronized void close() throws IOException {
        if (writer != null) {
            writer.close();
            writer = null;
            initialized = false;
        }
    }
}
