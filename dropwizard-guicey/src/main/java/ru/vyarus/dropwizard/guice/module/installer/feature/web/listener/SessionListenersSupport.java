package ru.vyarus.dropwizard.guice.module.installer.feature.web.listener;

import com.google.common.base.Joiner;
import com.google.common.collect.LinkedListMultimap;
import com.google.common.collect.Multimap;
import io.dropwizard.jetty.MutableServletContextHandler;
import io.dropwizard.lifecycle.Managed;
import org.eclipse.jetty.ee10.servlet.SessionHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.vyarus.dropwizard.guice.module.installer.util.FeatureUtils;
import java.util.EventListener;
import java.util.stream.Collectors;

/**
 * Session listeners can't be registered immediately in installer, because it will execute before
 * application run method and so session will not be configured. Class used as session listeners holder
 * and register them later using managed lifecycle.
 *
 * @author Vyacheslav Rusakov
 * @since 08.08.2016
 */
public class SessionListenersSupport implements Managed {

    private final Logger logger = LoggerFactory.getLogger(WebListenerInstaller.class);

    private final boolean failWithoutSession;

    private final Multimap<MutableServletContextHandler, EventListener> listeners = LinkedListMultimap.create();

    /**
     * Create support.
     *
     * @param failWithoutSession true to fail without session handler
     */
    public SessionListenersSupport(final boolean failWithoutSession) {
        this.failWithoutSession = failWithoutSession;
    }

    /**
     * Add listener for delayed registration.
     *
     * @param environment servlet environment
     * @param listener    listener
     */
    public void add(final MutableServletContextHandler environment, final EventListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void start() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stop() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
