package ru.vyarus.dropwizard.guice.module.context.stat;

import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import com.google.common.collect.Maps;
import java.time.Duration;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;
import static ru.vyarus.dropwizard.guice.module.context.stat.Stat.GuiceyTime;
import static ru.vyarus.dropwizard.guice.module.context.stat.Stat.JerseyTime;
import static ru.vyarus.dropwizard.guice.module.context.stat.Stat.OverallTime;

/**
 * Internal object, used to record startup stats. Guava {#Stopwatch} used for time measurements
 * (also native stopwatch time formatting is used).
 * All metrics are cumulative (all measurements are summed).
 *
 * @author Vyacheslav Rusakov
 * @since 27.07.2016
 */
public final class StatsTracker {

    private final Map<Stat, StatTimer> timers = Maps.newEnumMap(Stat.class);

    private final Map<Stat, Integer> counters = Maps.newEnumMap(Stat.class);

    private final GuiceStatsTracker guiceStats = new GuiceStatsTracker();

    private final Map<DetailStat, Map<Class<?>, Stopwatch>> detailStats = Maps.newEnumMap(DetailStat.class);

    /**
     * Create tracker.
     */
    public StatsTracker() {
        // start measuring overall time since guice bundle creation
        timer(OverallTime);
    }

    /**
     * If measured first time, returns new instance. For second and following measures returns the same instance
     * (to sum measurements).
     * Assumed proper usage: timer stat provided and returned watch correctly stopped.
     *
     * @param name statistic name
     * @return timer to measure time
     */
    public StatTimer timer(final Stat name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Stop running timer.
     *
     * @param name timer name
     */
    public void stopTimer(final Stat name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Detail stats used to record exact entity metric (like guicey bundle init or run time).
     *
     * @param name detail name
     * @param type target type
     * @return detail timer
     */
    public Stopwatch detailTimer(final DetailStat name, final Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Inserts value for first call and sum values for consequent calls.
     *
     * @param name  statistics name
     * @param count counter value
     */
    public void count(final Stat name, final int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Special methods for tracking time in jersey scope.
     * Such complication used to avoid using 3 different trackers in code.
     * Jersey initialization is performed after bundles run and so out of scope of GuiceBundle.
     *
     * @param name jersey statistics name
     */
    public void startJerseyTimer(final Stat name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Called to stop currently measured jersey metric (also stops main guice and jersey timers).
     *
     * @param name jersey statistic name
     */
    public void stopJerseyTimer(final Stat name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return collected timers map
     */
    public Map<Stat, Stopwatch> getTimers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param name detail stat name
     * @return detail stats
     */
    public Map<Class<?>, Duration> getDetails(final DetailStat name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return collected counters map
     */
    public Map<Stat, Integer> getCounters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return guice stats logger tracker object
     */
    public GuiceStatsTracker getGuiceStats() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Verify all timers stopped on application complete startup. As timers are inlinable, it is quite possible
     * to not call stop enough times.
     */
    public void verifyTimersDone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
