package ru.vyarus.dropwizard.guice.test.jupiter.ext.conf.track;

import ru.vyarus.dropwizard.guice.test.util.PrintUtils;
import java.time.Duration;

/**
 * Depending on test, application could be instantiated before all or before each test methods.
 * When executing methods of the same test, indicating increased time (e.g., each beforeEach).
 */
@SuppressWarnings("VisibilityModifier")
class PerformanceTrack {

    final GuiceyTestTime name;

    final GuiceyTestTime phase;

    // for simplicity, tracking increase between logs (that's what we actually need)
    Duration loggedDuration;

    Duration duration;

    PerformanceTrack(final GuiceyTestTime name, final GuiceyTestTime phase) {
        this.name = name;
        this.phase = phase;
    }

    void registerDuration(final Duration duration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isDurationChanged() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void markLogged() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isRoot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Duration getOverall() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Duration getIncrease() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
