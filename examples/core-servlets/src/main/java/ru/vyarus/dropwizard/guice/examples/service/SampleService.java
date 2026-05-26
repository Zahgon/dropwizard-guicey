package ru.vyarus.dropwizard.guice.examples.service;

import jakarta.inject.Singleton;

/**
 * @author Vyacheslav Rusakov
 * @since 31.12.2019
 */
@Singleton
public class SampleService {

    public String servletPart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String filterPart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String listenerPart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
