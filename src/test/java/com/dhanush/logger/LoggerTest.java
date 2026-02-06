package com.dhanush.logger;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class LoggerTest {
    private TestAppender testAppender;

    @BeforeEach
    void setUp() {
        testAppender = new TestAppender();
    }

    @Test
    void testLevelFiltering() {
        Logger logger = new Logger("test");
        logger.setLevel(LogLevel.WARN);
        logger.addAppender(testAppender);
        logger.setUseParentAppenders(false);

        logger.info("Info message"); // Should be filtered out
        logger.warn("Warn message"); // Should be kept
        logger.error("Error message"); // Should be kept
        logger.debug("Debug message"); // Should be filtered out

        assertEquals(2, testAppender.getRecords().size());
        assertEquals(LogLevel.WARN, testAppender.getRecords().get(0).level());
        assertEquals(LogLevel.ERROR, testAppender.getRecords().get(1).level());
    }

    @Test
    void testHierarchicalLevelInheritance() {
        LogManager manager = LogManager.getInstance();
        Logger parent = manager.getLogger("com.dhanush");
        parent.setLevel(LogLevel.ERROR);

        Logger child = manager.getLogger("com.dhanush.child");

        assertEquals(LogLevel.ERROR, child.getEffectiveLevel());

        child.setLevel(LogLevel.DEBUG);
        assertEquals(LogLevel.DEBUG, child.getEffectiveLevel());
    }

    @Test
    void testHierarchicalAppenderInheritance() {
        Logger parent = new Logger("parent");
        parent.addAppender(testAppender);

        Logger child = new Logger("parent.child");
        child.setParent(parent);

        child.info("Child message");

        assertEquals(1, testAppender.getRecords().size());
        assertEquals("Child message", testAppender.getRecords().get(0).message());
        assertEquals("parent.child", testAppender.getRecords().get(0).loggerName());
    }

    @Test
    void testUseParentAppendersFalse() {
        Logger parent = new Logger("parent");
        parent.addAppender(testAppender);

        Logger child = new Logger("parent.child");
        child.setParent(parent);
        child.setUseParentAppenders(false);

        child.info("Child message");

        assertEquals(0, testAppender.getRecords().size());
    }

    private static class TestAppender implements Appender {
        private final List<LogRecord> records = new ArrayList<>();
        private Formatter formatter = new SimpleFormatter();

        @Override
        public void append(LogRecord record) {
            records.add(record);
        }

        @Override
        public void setFormatter(Formatter formatter) {
            this.formatter = formatter;
        }

        @Override
        public Formatter getFormatter() {
            return formatter;
        }

        public List<LogRecord> getRecords() {
            return records;
        }
    }
}
