package ru.vyarus.dropwizard.guice.debug.report.jersey;

import com.google.common.collect.ImmutableSet;
import org.glassfish.jersey.internal.inject.InjectionResolver;
import org.glassfish.jersey.server.spi.internal.ValueParamProvider;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.container.ContainerResponseFilter;
import jakarta.ws.rs.container.DynamicFeature;
import jakarta.ws.rs.ext.*;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Configuration for jersey config report {@link JerseyConfigRenderer}.
 * <p>
 * When no items explicitly configured - everything will be showed.
 *
 * @author Vyacheslav Rusakov
 * @since 27.10.2019
 */
public class JerseyConfig {

    private static final Set<Class<?>> EXTENSION_TYPES = ImmutableSet.of(ExceptionMapper.class, ParamConverterProvider.class, ContextResolver.class, MessageBodyReader.class, MessageBodyWriter.class, ReaderInterceptor.class, WriterInterceptor.class, ContainerRequestFilter.class, ContainerResponseFilter.class, DynamicFeature.class, ValueParamProvider.class, InjectionResolver.class);

    // remember activation order
    private final Set<Class<?>> types = new LinkedHashSet<>();

    /**
     * Show exception mappers {@link ExceptionMapper}.
     *
     * @return config instance for chained calls
     */
    public JerseyConfig showExceptionMappers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Show message readers {@link MessageBodyReader}.
     *
     * @return config instance for chained calls
     */
    public JerseyConfig showMessageReaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Show message writers {@link MessageBodyWriter}.
     *
     * @return config instance for chained calls
     */
    public JerseyConfig showMessageWriters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Show read interceptors {@link ReaderInterceptor}.
     *
     * @return config instance for chained calls
     */
    public JerseyConfig showReadInterceptors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Show write interceptors {@link WriterInterceptor}.
     *
     * @return config instance for chained calls
     */
    public JerseyConfig showWriteInterceptors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Show request filters {@link ContainerRequestFilter}.
     *
     * @return config instance for chained calls
     */
    public JerseyConfig showRequestFilters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Show response filters {@link ContainerResponseFilter}.
     *
     * @return config instance for chained calls
     */
    public JerseyConfig showResponseFilters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Show dynamic features {@link DynamicFeature}.
     *
     * @return config instance for chained calls
     */
    public JerseyConfig showDynamicFeatures() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Show context resolvers {@link ContextResolver}.
     *
     * @return config instance for chained calls
     */
    public JerseyConfig showContextResolvers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Show param converters {@link ParamConverterProvider}.
     *
     * @return config instance for chained calls
     */
    public JerseyConfig showParamConverters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Show param value providers {@link ValueParamProvider}.
     *
     * @return config instance for chained calls
     */
    public JerseyConfig showParamValueProviders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Show injection resolvers {@link InjectionResolver}.
     *
     * @return config instance for chained calls
     */
    public JerseyConfig showInjectionResolvers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return types of extensions to show in report or all types if nothing configured
     */
    public Set<Class<?>> getRequiredTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
