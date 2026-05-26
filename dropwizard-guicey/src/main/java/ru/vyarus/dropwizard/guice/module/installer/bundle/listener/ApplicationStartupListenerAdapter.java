package ru.vyarus.dropwizard.guice.module.installer.bundle.listener;

import com.google.common.base.Throwables;
import ru.vyarus.dropwizard.guice.module.lifecycle.GuiceyLifecycleAdapter;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.jersey.ApplicationStartedEvent;

/**
 * {@link ApplicationStartupListener} adapter for guicey lifecycle.
 *
 * @author Vyacheslav Rusakov
 * @since 28.09.2019
 */
public class ApplicationStartupListenerAdapter extends GuiceyLifecycleAdapter {

    private final ApplicationStartupListener listener;

    /**
     * Create adapter.
     *
     * @param listener listener
     */
    public ApplicationStartupListenerAdapter(final ApplicationStartupListener listener) {
        this.listener = listener;
    }

    @Override
    protected void applicationStarted(final ApplicationStartedEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
