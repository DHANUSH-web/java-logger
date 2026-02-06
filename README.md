# Java Logger

A simple, core Java logging library with support for hierarchical loggers, custom appenders, and formatters.

## Features

- **Log Levels**: TRACE, DEBUG, INFO, WARN, ERROR, OFF.
- **Hierarchical Loggers**: Loggers are organized in a hierarchy (e.g., `com.example.App` is a child of `com.example`).
- **Inheritance**: Children loggers inherit log levels and appenders from their parents unless configured otherwise.
- **Custom Appenders**: Includes `ConsoleAppender` and `FileAppender` out of the box.
- **Custom Formatters**: Includes `SimpleFormatter` for human-readable logs.

## Usage

### Getting a Logger

```java
import com.dhanush.logger.Logger;
import com.dhanush.logger.LogManager;

public class MyClass {
    private static final Logger logger = LogManager.getInstance().getLogger(MyClass.class);

    public void doSomething() {
        logger.info("Doing something...");
        try {
            // ...
        } catch (Exception e) {
            logger.error("An error occurred", e);
        }
    }
}
```

### Configuration

By default, the root logger is configured with an `INFO` level and a `ConsoleAppender`.

```java
import com.dhanush.logger.Logger;
import com.dhanush.logger.LogManager;
import com.dhanush.logger.LogLevel;
import com.dhanush.logger.FileAppender;

public class App {
    public static void main(String[] args) {
        Logger logger = LogManager.getInstance().getLogger("com.dhanush");
        logger.setLevel(LogLevel.DEBUG);

        // Add a file appender
        logger.addAppender(new FileAppender("app.log"));

        logger.debug("Debug message");
    }
}
```

## License

MIT
