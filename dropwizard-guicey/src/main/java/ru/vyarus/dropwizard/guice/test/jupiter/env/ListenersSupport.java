package ru.vyarus.dropwizard.guice.test.jupiter.env;

import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import com.google.common.base.Throwables;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.function.ThrowingConsumer;
import ru.vyarus.dropwizard.guice.test.jupiter.env.listen.EventContext;
import ru.vyarus.dropwizard.guice.test.jupiter.env.listen.TestExecutionListener;
import ru.vyarus.dropwizard.guice.test.jupiter.ext.conf.track.GuiceyTestTime;
import ru.vyarus.dropwizard.guice.test.jupiter.ext.conf.track.TestExtensionsTracker;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Guicey test listeners support object.
 *
 * @author Vyacheslav Rusakov
 * @since 07.02.2025
 */
public class ListenersSupport {

    private final Set<TestExecutionListener> listeners = new LinkedHashSet<>();

    private final TestExtensionsTracker tracker;

    /**
     * Create support.
     *
     * @param tracker tracker
     */
    public ListenersSupport(final TestExtensionsTracker tracker) {
        this.tracker = tracker;
    }

    /**
     * Register listener.
     *
     * @param listener listener
     */
    public void addListener(final TestExecutionListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Application starting.
     *
     * @param context junit context
     */
    public void broadcastStarting(final ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Application started.
     *
     * @param context junit context
     */
    public void broadcastStart(final ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Before all test methods.
     *
     * @param context junit context
     */
    public void broadcastBeforeAll(final ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Before each test method.
     *
     * @param context junit context
     */
    public void broadcastBefore(final ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * After each test method.
     *
     * @param context junit context
     */
    public void broadcastAfter(final ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * After all test methods.
     *
     * @param context junit context
     */
    public void broadcastAfterAll(final ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Application stopping.
     *
     * @param context junit context
     */
    public void broadcastStopping(final ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Application stopped.
     *
     * @param context junit context
     */
    public void broadcastStop(final ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void broadcast(final ThrowingConsumer<TestExecutionListener> action) {
        if (!listeners.isEmpty()) {
            final Stopwatch timer = Stopwatch.createStarted();
            listeners.forEach(l -> {
                try {
                    action.accept(l);
                } catch (Throwable ex) {
                    Throwables.throwIfUnchecked(ex);
                    throw new IllegalStateException("Failed to execute listener", ex);
                }
            });
            tracker.performanceTrack(GuiceyTestTime.TestListeners, timer.elapsed());
        }
    }
}
