package com.dhanush.logger;

/**
 * An appender that writes logs to the console.
 */
public class ConsoleAppender implements Appender {
    private Formatter formatter = new SimpleFormatter();

    @Override
    public void append(LogRecord record) {
        System.out.print(formatter.format(record));
    }

    @Override
    public void setFormatter(Formatter formatter) {
        this.formatter = formatter;
    }

    @Override
    public Formatter getFormatter() {
        return formatter;
    }
}
