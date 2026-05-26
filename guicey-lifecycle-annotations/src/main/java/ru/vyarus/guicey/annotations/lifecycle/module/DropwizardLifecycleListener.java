package ru.vyarus.guicey.annotations.lifecycle.module;

import io.dropwizard.lifecycle.Managed;
import io.dropwizard.lifecycle.ServerLifecycleListener;
import org.eclipse.jetty.server.Server;
import ru.vyarus.guicey.annotations.lifecycle.PostStartup;
import ru.vyarus.guicey.annotations.lifecycle.module.collector.MethodsCollector;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

/**
 * Listener bean used to process annotated methods in appropriate dropwizard lifecycle phases.
 *
 * @author Vyacheslav Rusakov
 * @since 26.11.2018
 */
public class DropwizardLifecycleListener implements ServerLifecycleListener, Managed {

    private final MethodsCollector collector;

    /**
     * Create lifecycle listener.
     *
     * @param collector lifecycle methods registry
     */
    public DropwizardLifecycleListener(final MethodsCollector collector) {
        this.collector = collector;
    }

    @Override
    public void start() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void serverStarted(final Server server) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stop() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
