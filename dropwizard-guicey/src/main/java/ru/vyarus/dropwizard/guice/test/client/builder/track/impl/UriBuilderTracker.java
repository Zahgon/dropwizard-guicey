package ru.vyarus.dropwizard.guice.test.client.builder.track.impl;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import jakarta.ws.rs.core.UriBuilder;
import jakarta.ws.rs.core.UriBuilderException;
import ru.vyarus.dropwizard.guice.module.installer.util.PathUtils;
import ru.vyarus.dropwizard.guice.test.client.builder.track.RequestData;
import ru.vyarus.dropwizard.guice.url.resource.ResourceAnalyzer;
import java.lang.reflect.Method;
import java.net.URI;
import java.util.Map;

/**
 * {@link jakarta.ws.rs.core.UriBuilder} tracker for
 * {@link ru.vyarus.dropwizard.guice.test.client.builder.track.RequestTracker}.
 * <p>
 * Path modification like {@link #scheme(String)} or {@link #replacePath(String)} or
 * {@link #replaceQueryParam(String, Object...)} are tracked as simple path or parameter assignment.
 * Total accuracy is not important: it's important to DETECT all changes and show the calling source for them.
 *
 * @author Vyacheslav Rusakov
 * @since 06.10.2025
 */
@SuppressWarnings("PMD.TooManyMethods")
public class UriBuilderTracker extends UriBuilder {

    private final RequestData data;

    private final UriBuilder builder;

    /**
     * Create builder tracker.
     *
     * @param data data collector
     * @param builder real builder
     */
    public UriBuilderTracker(final RequestData data, final UriBuilder builder) {
        this.data = data;
        this.builder = builder;
    }

    @SuppressWarnings({ "checkstyle:NoClone", "PMD.CloneMethodMustImplementCloneable" })
    @Override
    public UriBuilderTracker clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UriBuilder uri(final URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UriBuilder uri(final String uriTemplate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UriBuilder scheme(final String scheme) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UriBuilder schemeSpecificPart(final String ssp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UriBuilder userInfo(final String ui) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UriBuilder host(final String host) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UriBuilder port(final int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UriBuilder replacePath(final String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UriBuilder path(final String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UriBuilder path(final Class resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UriBuilder path(final Class resource, final String method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UriBuilder path(final Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UriBuilder segment(final String... segments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UriBuilder replaceMatrix(final String matrix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UriBuilder matrixParam(final String name, final Object... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UriBuilder replaceMatrixParam(final String name, final Object... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UriBuilder replaceQuery(final String query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UriBuilder queryParam(final String name, final Object... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UriBuilder replaceQueryParam(final String name, final Object... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UriBuilder fragment(final String fragment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UriBuilder resolveTemplate(final String name, final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UriBuilder resolveTemplate(final String name, final Object value, final boolean encodeSlashInPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UriBuilder resolveTemplateFromEncoded(final String name, final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UriBuilder resolveTemplates(final Map<String, Object> templateValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UriBuilder resolveTemplates(final Map<String, Object> templateValues, final boolean encodeSlashInPath) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UriBuilder resolveTemplatesFromEncoded(final Map<String, Object> templateValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ---------------------------------------------------------------------- NOT TRACKED
    @Override
    public URI buildFromMap(final Map<String, ?> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public URI buildFromMap(final Map<String, ?> values, final boolean encodeSlashInPath) throws IllegalArgumentException, UriBuilderException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public URI buildFromEncodedMap(final Map<String, ?> values) throws IllegalArgumentException, UriBuilderException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public URI build(final Object... values) throws IllegalArgumentException, UriBuilderException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public URI build(final Object[] values, final boolean encodeSlashInPath) throws IllegalArgumentException, UriBuilderException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public URI buildFromEncoded(final Object... values) throws IllegalArgumentException, UriBuilderException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toTemplate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Multimap<String, String> parseParams(final String params, final String separator) {
        final String[] pars = params.split(separator);
        final Multimap<String, String> vals = HashMultimap.create();
        for (String param : pars) {
            final String[] parts = param.split("=");
            if (parts.length == 2) {
                vals.put(parts[0], parts[1]);
            } else {
                vals.put(parts[0], null);
            }
        }
        return vals;
    }
}
