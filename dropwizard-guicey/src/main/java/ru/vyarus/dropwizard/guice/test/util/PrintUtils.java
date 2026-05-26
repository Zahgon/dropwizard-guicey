package ru.vyarus.dropwizard.guice.test.util;

import org.junit.jupiter.api.extension.ExtensionContext;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/**
 * Utilities for test console reports formatting.
 *
 * @author Vyacheslav Rusakov
 * @since 12.02.2025
 */
@SuppressWarnings("PMD.GodClass")
public final class PrintUtils {

    private static final String DURATION_FORMATION = "%2.3f %s";

    private static final String VALUE_FORMATION = "%2.3f";

    private PrintUtils() {
    }

    /**
     * This is the same string as shown in the default Object.toString (@hash part).
     *
     * @param object object to get identity for
     * @return object identity string
     */
    public static String identity(final Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts arguments to string.
     *
     * @param args      arguments
     * @param maxLength maximum string length to keep (longer strings get truncated)
     * @return string representation of incoming arguments
     */
    public static String[] toStringArguments(final Object[] args, final int maxLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts any value (object) to string. Rules:
     * - Primitive values, number and booleans stored as is
     * - String values could be truncated
     * - Objects represented as ObjectType@instanceHash
     * - null is "null"
     *
     * @param value     value to convert to string
     * @param maxLength maximum string length to keep
     * @return string representation for the object
     */
    public static String toStringValue(final Object value, final int maxLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Render duration together with increase indication: overall time (increase since last report).
     *
     * @param overall  overall duration (including increase) (could be null)
     * @param increase increase since last report (could be null)
     * @return string representation for suration
     */
    public static String renderTime(final Duration overall, final Duration increase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Render duration in milliseconds (2 decimal signs precision).
     *
     * @param duration duration
     * @return string representation
     */
    public static String ms(final Duration duration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param nanos time in nanoseconds
     * @return string representation
     */
    public static String ms(final long nanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Format nano value in milliseconds with required precision (decimal numbers).
     *
     * @param nanos     value in nanoseconds
     * @param precision required precision (decimal numbers)
     * @return formatted value
     */
    public static String formatMs(final long nanos, final int precision) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Time assumed to come from metrics snapshot.
     *
     * @param time time to format
     * @return string representation (in ms)
     */
    public static String formatMetric(final double time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Formats time, obtained from metrics snapshot to target unit.
     *
     * @param time time to format
     * @param unit target unit
     * @return string representation (in selected unit)
     */
    public static String formatMetric(final double time, final TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Universal header string for performance reports in test to clearly identify current context.
     *
     * @param context junit context
     * @return performance report header
     */
    public static String getPerformanceReportSeparator(final ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String toStringCollection(final Collection<?> list, final int maxLength) {
        final StringBuilder builder = new StringBuilder("(").append(list.size()).append(")[");
        if (!list.isEmpty()) {
            builder.append(' ');
        }
        final Iterator<?> it = list.iterator();
        int cnt = 0;
        // show up to 10 values
        while (it.hasNext() && cnt < 10) {
            builder.append(cnt > 0 ? "," : "").append(toStringValue(it.next(), maxLength));
            cnt++;
        }
        if (list.size() > 10) {
            builder.append(",...");
        }
        if (!list.isEmpty()) {
            builder.append(' ');
        }
        return builder.append(']').toString();
    }

    private static String toStringArray(final Object[] array, final int maxLength) {
        return toStringCollection(Arrays.asList(array), maxLength);
    }

    @SuppressWarnings("PMD.ExhaustiveSwitchHasDefault")
    private static String toStringUnit(final TimeUnit unit) {
        final String res;
        switch(unit) {
            case NANOSECONDS:
                res = "ns";
                break;
            case MICROSECONDS:
                res = "μs";
                break;
            case MILLISECONDS:
                res = "ms";
                break;
            case SECONDS:
                res = "s";
                break;
            case MINUTES:
                res = "m";
                break;
            case HOURS:
                res = "h";
                break;
            case DAYS:
                res = "d";
                break;
            default:
                res = unit.toString().toLowerCase();
                break;
        }
        return res;
    }

    private static double convertDuration(final double duration, final TimeUnit durationUnit) {
        final double durationFactor = 1.0 / durationUnit.toNanos(1);
        return duration * durationFactor;
    }
}
