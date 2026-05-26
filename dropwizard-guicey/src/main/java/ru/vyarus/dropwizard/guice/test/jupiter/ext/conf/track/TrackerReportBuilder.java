package ru.vyarus.dropwizard.guice.test.jupiter.ext.conf.track;

import org.junit.jupiter.api.extension.ExtensionContext;
import ru.vyarus.dropwizard.guice.test.util.PrintUtils;
import ru.vyarus.dropwizard.guice.test.util.TestSetupUtils;
import java.time.Duration;
import java.util.List;
import java.util.Map;

/**
 * Guicey test extensions debug reports builder.
 *
 * @author Vyacheslav Rusakov
 * @since 07.03.2025
 */
public final class TrackerReportBuilder {

    private TrackerReportBuilder() {
    }

    /**
     * Render hooks and setup objects report.
     *
     * @param configPrefix configuration override prefix
     * @param setups       setup objects sources
     * @param hooks        hooks sources
     * @return rendered report
     */
    public static String buildSetupReport(final String configPrefix, final List<String> setups, final List<String> hooks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Render performance report.
     *
     * @param tracks  performance tracks
     * @param context junit context
     * @param phase   current phase
     * @return rendered report
     */
    public static String buildPerformanceReport(final List<PerformanceTrack> tracks, final ExtensionContext context, final GuiceyTestTime phase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Render configuration modifications report.
     *
     * @param configPrefix config override prefix
     * @param modifiers    modifiers
     * @return rendered report
     */
    public static String buildConfigsReport(final String configPrefix, final List<String> modifiers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void logTracks(final StringBuilder res, final List<String> tracks) {
        for (String st : tracks) {
            res.append("\t\t").append(st).append('\n');
        }
        res.append('\n');
    }
}
