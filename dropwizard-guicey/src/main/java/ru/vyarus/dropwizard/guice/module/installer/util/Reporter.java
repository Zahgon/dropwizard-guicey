package ru.vyarus.dropwizard.guice.module.installer.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.Marker;
import org.slf4j.MarkerFactory;
import ru.vyarus.dropwizard.guice.module.installer.FeatureInstaller;

/**
 * Helper class to simplify installers dropwizard style report building.
 *
 * @author Vyacheslav Rusakov
 * @since 12.10.2014
 */
@SuppressWarnings("PMD.AvoidStringBufferField")
public class Reporter {

    /**
     * Newline.
     */
    public static final String NEWLINE = String.format("%n");

    /**
     * Tab.
     */
    public static final String TAB = "    ";

    // marker to be able switch off reports easily
    private static final Marker MARKER = MarkerFactory.getMarker("installer reporter");

    private final Logger logger;

    private StringBuilder message;

    private int counter;

    private boolean wasEmptyLine;

    /**
     * Create reporter.
     *
     * @param type  installer type
     * @param title title
     */
    public Reporter(final Class<? extends FeatureInstaller> type, final String title) {
        this.logger = LoggerFactory.getLogger(type);
        this.message = new StringBuilder();
        message.append(title).append(NEWLINE);
        emptyLine();
    }

    /**
     * Prints formatted line.
     *
     * @param line line with {@code String.format} syntax
     * @param args message arguments
     * @return reporter instance
     */
    public final Reporter line(final String line, final Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Prints empty line.
     *
     * @return reporter instance
     */
    public final Reporter emptyLine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes empty line if something was printed before and it was not {@link #emptyLine()}.
     *
     * @return reporter instance
     */
    public final Reporter separate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Prints composed report into logger or do nothing if no lines were provided.
     */
    public void report() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
