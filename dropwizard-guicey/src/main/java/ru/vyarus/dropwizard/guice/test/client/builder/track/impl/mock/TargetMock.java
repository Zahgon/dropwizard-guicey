package ru.vyarus.dropwizard.guice.test.client.builder.track.impl.mock;

import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.client.WebTarget;
import jakarta.ws.rs.core.Configuration;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.UriBuilder;
import java.net.URI;
import java.util.Map;

/**
 * {@link jakarta.ws.rs.client.WebTarget} mock object. Used to track configuration correctness in
 * {@link ru.vyarus.dropwizard.guice.test.client.builder.track.RequestTracker} without real target.
 *
 * @author Vyacheslav Rusakov
 * @since 04.10.2025
 */
@SuppressWarnings("PMD.TooManyMethods")
public class TargetMock implements WebTarget {

    // used to collect uri changes to be able to show the resulted url
    private final UriBuilder uriBuilder = UriBuilder.newInstance();

    @Override
    public URI getUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UriBuilder getUriBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public WebTarget path(final String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public WebTarget resolveTemplate(final String name, final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public WebTarget resolveTemplate(final String name, final Object value, final boolean encodeSlashInPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public WebTarget resolveTemplateFromEncoded(final String name, final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public WebTarget resolveTemplates(final Map<String, Object> templateValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public WebTarget resolveTemplates(final Map<String, Object> templateValues, final boolean encodeSlashInPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public WebTarget resolveTemplatesFromEncoded(final Map<String, Object> templateValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public WebTarget matrixParam(final String name, final Object... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public WebTarget queryParam(final String name, final Object... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Invocation.Builder request() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Invocation.Builder request(final String... acceptedResponseTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Invocation.Builder request(final MediaType... acceptedResponseTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Configuration getConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public WebTarget property(final String name, final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public WebTarget register(final Class<?> componentClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public WebTarget register(final Class<?> componentClass, final int priority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public WebTarget register(final Class<?> componentClass, final Class<?>... contracts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public WebTarget register(final Class<?> componentClass, final Map<Class<?>, Integer> contracts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public WebTarget register(final Object component) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public WebTarget register(final Object component, final int priority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public WebTarget register(final Object component, final Class<?>... contracts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public WebTarget register(final Object component, final Map<Class<?>, Integer> contracts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
