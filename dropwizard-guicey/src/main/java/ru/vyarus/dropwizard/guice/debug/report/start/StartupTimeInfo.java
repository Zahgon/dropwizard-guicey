package ru.vyarus.dropwizard.guice.debug.report.start;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import org.eclipse.jetty.util.Uptime;
import ru.vyarus.dropwizard.guice.module.context.stat.StatsInfo;
import ru.vyarus.dropwizard.guice.module.installer.bundle.GuiceyBundle;
import java.time.Duration;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Startup time aggregation object (for startup report). There are 3 main phases: init - everything from start till
 * last dw bundle init, run - dw bundles run (configuration and environment creation tracked separately as time
 * between bundles init and run), web - everything after bundles run until jersey lifecycle start (also includes
 * application run method).
 *
 * @author Vyacheslav Rusakov
 * @since 07.03.2025
 */
public class StartupTimeInfo {

    // jvm time before application start
    private final long jvmStart = Uptime.getUptime();

    // from guice bundle creation until last dropwizard bundle init (not include app init method)
    private Duration initTime;

    // last dropwizard bundle run finished (time since app start); does not include app run method)
    private Duration runPoint;

    // exclusive web lifecycle start time
    private Duration webTime;

    // time since start for each dropwizard bundle (can't be counted exclusively)
    private final Map<Class<?>, Duration> bundlesInitPoints = new LinkedHashMap<>();

    private final Multimap<Class<?>, Class<?>> guiceyBundleTransitives = ArrayListMultimap.create();

    private List<Class<? extends GuiceyBundle>> guiceyBundlesInitOrder;

    // exclusive run time for each bundle
    private final Map<Class<?>, Duration> bundlesRunTimes = new LinkedHashMap<>();

    private Duration initListenersTime;

    private Duration runListenersTime;

    private Duration initInstallersTime;

    private Duration initExtensionsTime;

    // configuration and environment creation time
    private Duration dwPreRunTime;

    // pure jersey time
    private Duration jerseyTime;

    // time between lifecycle starting and start
    private Duration lifecycleTime;

    // have to separate - otherwise can't differentiate them
    private final Map<Class, Duration> managedTimes = new LinkedHashMap<>();

    // managed or lifecycle
    private final Map<Class, String> managedTypes = new LinkedHashMap<>();

    private final List<Class> initEvents = new ArrayList<>();

    private final List<Class> runEvents = new ArrayList<>();

    private final List<Class> webEvents = new ArrayList<>();

    private StatsInfo stats;

    /**
     * @return jvm time before application
     */
    public long getJvmStart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return from guice bundle creation until last dropwizard bundle init (not include app init method)
     */
    public Duration getInitTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param initTime overall init time
     */
    public void setInitTime(final Duration initTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return guice bundles hierarchy
     */
    public Multimap<Class<?>, Class<?>> getGuiceyBundleTransitives() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return guicey bundles in initialization order
     */
    public List<Class<? extends GuiceyBundle>> getGuiceyBundlesInitOrder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param guiceyBundlesInitOrder guicey bundles in initialization order
     */
    public void setGuiceyBundlesInitOrder(final List<Class<? extends GuiceyBundle>> guiceyBundlesInitOrder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return last dropwizard bundle run finished (time since app start); does not include app run method)
     */
    public Duration getRunPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param runPoint last dropwizard bundle run finished
     */
    public void setRunPoint(final Duration runPoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return exclusive web lifecycle start time
     */
    public Duration getWebTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param webTime exclusive web lifecycle start time
     */
    public void setWebTime(final Duration webTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return time since start for each dropwizard bundle (can't be counted exclusively)
     */
    public Map<Class<?>, Duration> getBundlesInitPoints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return bundles run times
     */
    public Map<Class<?>, Duration> getBundlesRunTimes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return overall listeners time during initialization
     */
    public Duration getInitListenersTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param initListenersTime overall listeners time during initialization
     */
    public void setInitListenersTime(final Duration initListenersTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return overall listeners time during run
     */
    public Duration getRunListenersTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param runListenersTime overall listeners time during run
     */
    public void setRunListenersTime(final Duration runListenersTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return overall extensions init time
     */
    public Duration getInitExtensionsTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param initExtensionsTime overall extensions init time
     */
    public void setInitExtensionsTime(final Duration initExtensionsTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return overall installers init time
     */
    public Duration getInitInstallersTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param initInstallersTime overall installers init time
     */
    public void setInitInstallersTime(final Duration initInstallersTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return time between last dw bundle init and first run (config and environment creation)
     */
    public Duration getDwPreRunTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param dwPreRunTime time between last dw bundle init and first run (config and environment creation)
     */
    public void setDwPreRunTime(final Duration dwPreRunTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return jersey time
     */
    public Duration getJerseyTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param jerseyTime jersey time
     */
    public void setJerseyTime(final Duration jerseyTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return jersey startup time
     */
    public Duration getLifecycleTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param lifecycleTime jersey startup time
     */
    public void setLifecycleTime(final Duration lifecycleTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return managed objects startup times
     */
    public Map<Class, Duration> getManagedTimes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return types of managed objects
     */
    public Map<Class, String> getManagedTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return guicey events executed during initialization
     */
    public List<Class> getInitEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return guicey events executed during run
     */
    public List<Class> getRunEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return guicey events executed during web start
     */
    public List<Class> getWebEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return stats instance
     */
    public StatsInfo getStats() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param stats stats instance
     */
    public void setStats(final StatsInfo stats) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
