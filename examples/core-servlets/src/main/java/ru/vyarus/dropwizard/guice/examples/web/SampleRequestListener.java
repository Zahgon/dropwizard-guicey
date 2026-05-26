package ru.vyarus.dropwizard.guice.examples.web;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.vyarus.dropwizard.guice.examples.service.SampleService;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import jakarta.servlet.ServletRequestEvent;
import jakarta.servlet.ServletRequestListener;
import jakarta.servlet.annotation.WebListener;

/**
 * @author Vyacheslav Rusakov
 * @since 31.12.2019
 */
@WebListener
@Singleton
public class SampleRequestListener implements ServletRequestListener {

    private final Logger logger = LoggerFactory.getLogger(SampleRequestListener.class);

    private int calls;

    @Inject
    private SampleService service;

    @Override
    public void requestDestroyed(ServletRequestEvent sre) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void requestInitialized(ServletRequestEvent sre) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getCalls() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
