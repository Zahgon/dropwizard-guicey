package ru.vyarus.dropwizard.guice.debug.report.start;

import com.google.common.base.MoreObjects;
import ru.vyarus.dropwizard.guice.debug.util.RenderUtils;
import ru.vyarus.dropwizard.guice.module.context.stat.DetailStat;
import ru.vyarus.dropwizard.guice.test.util.PrintUtils;
import java.time.Duration;

/**
 * Render shutdown time report. Could only show stopping-stop lifecycle time and managed objects stop method call.
 *
 * @author Vyacheslav Rusakov
 * @since 10.03.2025
 */
public class ShutdownTimeRenderer {

    /**
     * Render shutdown report.
     *
     * @param info shutdown times
     * @return rendered report
     */
    public String render(final ShutdownTimeInfo info) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String line(final int shift, final String name, final Duration duration) {
        return line(shift, name, null, duration, null);
    }

    private String line(final int shift, final String name, final String prefix, final Duration duration, final String postfix) {
        return tab(shift) + format(name, prefix, duration, postfix);
    }

    private String format(final String name, final String prefix, final Duration duration, final String postfix) {
        return String.format("%-35s: %s%s%s%n", name, MoreObjects.firstNonNull(prefix, ""), PrintUtils.ms(duration), MoreObjects.firstNonNull(postfix, ""));
    }

    private String tab(final int shift) {
        final StringBuilder res = new StringBuilder();
        for (int i = 0; i < shift; i++) {
            res.append('\t');
        }
        return res.toString();
    }
}
