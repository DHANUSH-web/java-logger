package com.dhanush.logger;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

/**
 * A simple formatter that outputs logs in a human-readable format.
 */
public class SimpleFormatter implements Formatter {
    private static final DateTimeFormatter DATE_TIME_FORMATTER =
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS")
                         .withZone(ZoneId.systemDefault());

    @Override
    public String format(LogRecord record) {
        StringBuilder sb = new StringBuilder();
        sb.append(DATE_TIME_FORMATTER.format(record.timestamp()))
          .append(" [")
          .append(record.threadName())
          .append("] ")
          .append(record.level())
          .append(" ")
          .append(record.loggerName())
          .append(" - ")
          .append(record.message());

        if (record.throwable() != null) {
            sb.append("\n");
            StringWriter sw = new StringWriter();
            PrintWriter pw = new PrintWriter(sw);
            record.throwable().printStackTrace(pw);
            sb.append(sw.toString());
        }

        sb.append("\n");
        return sb.toString();
    }
}
