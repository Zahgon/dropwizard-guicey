package ru.vyarus.dropwizard.guice.module.context.stat;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/**
 * Guice logs internal stats with java util logger ({@link com.google.inject.internal.util.ContinuousStopwatch}).
 * In order to intercept these messages, append custom handler to this logger, but just for injector creation time.
 */
public class GuiceStatsTracker {

    private final List<String> messages = new ArrayList<>();

    private Level originalLevel;

    private final Handler handler = new LogsInterceptor();

    /**
     * Cut off guice logger from parent handlers and add individual handler to intercept log messages.
     */
    public void injectLogsInterceptor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * After injector creation reset logger back to parent handler.
     */
    public void resetStatsLogger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return guice injector creation stat messages with non zero time
     */
    public List<String> getMessages() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Logger getLogger() {
        // string used instead of safer class reference due to OSGI issue (#187)
        // (internal package reference not possible - cause class not found)
        return Logger.getLogger("com.google.inject.internal.util.ContinuousStopwatch");
    }

    /**
     * Intercept guice stats logs.
     */
    private final class LogsInterceptor extends Handler {

        @Override
        public void publish(final LogRecord logRecord) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void flush() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void close() throws SecurityException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
