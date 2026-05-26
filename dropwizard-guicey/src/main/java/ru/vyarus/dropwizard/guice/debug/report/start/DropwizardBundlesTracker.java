package ru.vyarus.dropwizard.guice.debug.report.start;

import com.google.common.base.Stopwatch;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import io.dropwizard.core.Configuration;
import io.dropwizard.core.ConfiguredBundle;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.vyarus.dropwizard.guice.GuiceBundle;
import ru.vyarus.dropwizard.guice.debug.util.RenderUtils;
import ru.vyarus.dropwizard.guice.module.context.stat.DetailStat;
import ru.vyarus.dropwizard.guice.module.context.stat.Stat;
import ru.vyarus.dropwizard.guice.module.context.stat.StatsInfo;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Dropwizard bundles tracker for startup time report. Replaces bundles list inside
 * {@link io.dropwizard.core.setup.Bootstrap} object to detect bundles addition and wrap them to track
 * run phase. Note that bundle added to collection AFTER initialization call. Also, bundle may add other bundles,
 * which initialization would be called immediately and so it is impossible to measure initialization time
 * of each bundle. So, instead of measuring bundle init time, bundle init done point is registered (it should
 * be enough to highlight slow bundles).
 * <p>
 * It is not possible to measure init time for bundles, registered before the guice bundle. Warning would be shown.
 *
 * @author Vyacheslav Rusakov
 * @since 09.03.2025
 */
@SuppressFBWarnings({ "CT_CONSTRUCTOR_THROW", "EQ_DOESNT_OVERRIDE_EQUALS", "SE_BAD_FIELD" })
public class DropwizardBundlesTracker extends ArrayList<ConfiguredBundle> {

    /**
     * Logger.
     */
    private final Logger logger = LoggerFactory.getLogger(DropwizardBundlesTracker.class);

    /**
     * Stats.
     */
    private final StatsInfo stats;

    /**
     * Startup info.
     */
    private final StartupTimeInfo info;

    /**
     * OverallTime stat would finish with lifecycle listener event slightly earlier than listener in startup
     * diagnostic (because it will be registered later). Use custom timer for more accurate time measuring.
     */
    private final Stopwatch webTimer = Stopwatch.createUnstarted();

    // start timer since guice bundle startup - the earliest point we can track
    /**
     * Create bundles tracker.
     *
     * @param stats     stat objects
     * @param info      startup time data
     * @param bootstrap bootstrap instance
     */
    public DropwizardBundlesTracker(final StatsInfo stats, final StartupTimeInfo info, final Bootstrap bootstrap) {
        this.stats = stats;
        this.info = info;
        injectTracker(bootstrap);
    }

    /**
     * @return web time tracker
     */
    public Stopwatch getWebTimer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean add(final ConfiguredBundle configuredBundle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void add(final int index, final ConfiguredBundle element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean addAll(final Collection<? extends ConfiguredBundle> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean addAll(final int index, final Collection<? extends ConfiguredBundle> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConfiguredBundle set(final int index, final ConfiguredBundle element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    private void injectTracker(final Bootstrap bootstrap) {
        try {
            final Field configuredBundles = Bootstrap.class.getDeclaredField("configuredBundles");
            configuredBundles.setAccessible(true);
            final List<ConfiguredBundle> existing = (List<ConfiguredBundle>) configuredBundles.get(bootstrap);
            if (!existing.isEmpty()) {
                logger.warn("Initialization time not tracked for bundles (move them after guice bundle to " + "measure time): {}", existing.stream().map(configuredBundle -> RenderUtils.getClassName(configuredBundle.getClass())).collect(Collectors.joining(", ")));
                // pack with tracker (for run phase)
                existing.forEach(this::add);
            }
            configuredBundles.set(bootstrap, this);
        } catch (Exception e) {
            throw new IllegalStateException("Failed to inject bootstrap bundles tracker", e);
        }
    }

    /**
     * Wrapper object (delegate) for registered dropwizard bundles to be able to measure bundle run time.
     */
    private class BundleRunTracker implements ConfiguredBundle<Configuration> {

        private final ConfiguredBundle bundle;

        BundleRunTracker(final ConfiguredBundle bundle) {
            this.bundle = bundle;
        }

        @Override
        @SuppressWarnings("unchecked")
        public void run(final Configuration configuration, final Environment environment) throws Exception {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
