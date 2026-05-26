package ru.vyarus.dropwizard.guice.test.log;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.spi.ILoggingEvent;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Log records selector object. To avoid tons of selection methods with different parameters, all selection methods
 * return sub-selector object for further selections. At any selection step events could be obtained with
 * {@link #events()} or {@link #messages()}.
 *
 * @author Vyacheslav Rusakov
 * @since 28.02.2025
 */
public class LogsSelector {

    /**
     * Events.
     */
    protected final List<ILoggingEvent> list;

    /**
     * Create collector.
     *
     * @param list events list
     */
    public LogsSelector(final List<ILoggingEvent> list) {
        this.list = list;
    }

    /**
     * @return true when no logs recorded
     */
    public boolean empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return count of log records
     */
    public int count() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return list of raw events
     */
    public List<ILoggingEvent> events() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return formatted messages (without logger class, raw message)
     */
    public List<String> messages() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param mapper mapper function
     * @return messages after custom formatter
     */
    public List<String> messages(final Function<ILoggingEvent, String> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the last recorded event
     */
    public ILoggingEvent lastEvent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the last recorded message
     */
    public String lastMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param loggerName logger name
     * @return true if logged messages found for required logger
     */
    public boolean has(final String loggerName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param logger logger class
     * @return true if logged messages found for required logger
     */
    public boolean has(final Class<?> logger) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param level required level
     * @return true if logged messages found for required level
     */
    public boolean has(final org.slf4j.event.Level level) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Generic event selector.
     *
     * @param predicate selection predicate
     * @return selector for selected events
     */
    public LogsSelector select(final Predicate<ILoggingEvent> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param levels required levels
     * @return sub selector with filtered logs from other levels
     */
    public LogsSelector level(final org.slf4j.event.Level... levels) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param loggerNames logger name
     * @return sub selector with filtered logs from other loggers
     */
    public LogsSelector logger(final String... loggerNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param logger logger class
     * @return sub selector with filtered logs from other loggers
     */
    public LogsSelector logger(final Class<?>... logger) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param messagePart message to find in logged messages
     * @return sub selector with log records containing provided string
     */
    public LogsSelector containing(final String messagePart) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param regex regular expression
     * @return sub selector with log records matching provided regex (matched by find)
     */
    public LogsSelector matching(final String regex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
