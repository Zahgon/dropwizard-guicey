package ru.vyarus.dropwizard.guice.examples.service;

import jakarta.inject.Singleton;

/**
 * @author Vyacheslav Rusakov
 * @since 27.07.2017
 */
@Singleton
public class SampleService {

    // state used to show that service instance is the same for guice and sub-resource
    private String state;

    public void setState(String state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String applyState(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
