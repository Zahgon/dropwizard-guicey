package ru.vyarus.dropwizard.guice.test.client.builder.track.impl;

import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.client.WebTarget;
import jakarta.ws.rs.core.Configuration;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.UriBuilder;
import org.jspecify.annotations.Nullable;
import ru.vyarus.dropwizard.guice.test.client.builder.track.RequestData;
import ru.vyarus.dropwizard.guice.test.client.builder.track.RequestTracker;
import ru.vyarus.dropwizard.guice.test.client.builder.track.impl.mock.TargetMock;
import java.net.URI;
import java.util.Arrays;
import java.util.Map;

/**
 * {@link jakarta.ws.rs.client.WebTarget} object tracker. Used to intercept configuration calls and verify
 * correctness in tests. Does not support direct async and rx apis.
 *
 * @author Vyacheslav Rusakov
 * @since 04.10.2025
 */
@SuppressWarnings({ "PMD.TooManyMethods", "PMD.AvoidFieldNameMatchingMethodName" })
public class TargetTracker implements WebTarget, TrackableData {

    private final RequestTracker tracker;

    private final RequestData data;

    private WebTarget target;

    private UriBuilder uriBuilder;

    /**
     * Create an empty web target wrapper (wihtout real target).
     *
     * @param tracker request tracker object
     */
    public TargetTracker(final RequestTracker tracker) {
        this(tracker, null);
    }

    /**
     * Create a web target wrapper.
     *
     * @param tracker request tracker object
     * @param target  real target object
     */
    public TargetTracker(final RequestTracker tracker, @Nullable final WebTarget target) {
        this.tracker = tracker;
        this.data = tracker.getRawData();
        // in case of null just a mock to avoid null
        this.target = target == null ? new TargetMock() : target;
        uriBuilder = new UriBuilderTracker(data, this.target.getUriBuilder());
    }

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

    @Override
    public RequestTracker getTracker() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void target(final WebTarget target) {
        if (target == null) {
            return;
        }
        this.target = target;
    }
}
