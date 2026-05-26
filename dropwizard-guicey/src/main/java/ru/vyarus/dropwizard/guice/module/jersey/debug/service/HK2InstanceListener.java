package ru.vyarus.dropwizard.guice.module.jersey.debug.service;

import com.google.common.collect.Lists;
import org.glassfish.hk2.api.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import java.util.List;

/**
 * Listens HK2 for created services and checks correctness for services registered by
 * {@link ru.vyarus.dropwizard.guice.module.installer.install.JerseyInstaller} based installers.
 *
 * @author Vyacheslav Rusakov
 * @since 15.01.2016
 */
@Singleton
public class HK2InstanceListener implements InstanceLifecycleListener {

    private final Logger logger = LoggerFactory.getLogger(HK2InstanceListener.class);

    private final ContextDebugService contextDebugService;

    /**
     * Create instance listener.
     *
     * @param contextDebugService context debug service
     */
    @Inject
    public HK2InstanceListener(final ContextDebugService contextDebugService) {
        this.contextDebugService = contextDebugService;
    }

    @Override
    public Filter getFilter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void lifecycleEvent(final InstanceLifecycleEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
