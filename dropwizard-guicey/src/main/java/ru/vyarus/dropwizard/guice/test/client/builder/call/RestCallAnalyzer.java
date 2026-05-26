package ru.vyarus.dropwizard.guice.test.client.builder.call;

import com.google.common.base.Preconditions;
import com.google.inject.Injector;
import jakarta.inject.Provider;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.MediaType;
import org.glassfish.jersey.internal.inject.InjectionManager;
import org.jspecify.annotations.Nullable;
import ru.vyarus.dropwizard.guice.test.client.ResourceClient;
import ru.vyarus.dropwizard.guice.test.client.builder.FormBuilder;
import ru.vyarus.dropwizard.guice.test.client.builder.TestClientRequestBuilder;
import ru.vyarus.dropwizard.guice.url.model.ResourceMethodInfo;
import ru.vyarus.dropwizard.guice.url.resource.ResourceAnalyzer;
import ru.vyarus.dropwizard.guice.url.resource.params.ResourceParametersConverter;
import ru.vyarus.dropwizard.guice.url.util.Caller;

/**
 * Allows using direct call for a resource method to configure rest client endpoint: target url is configured from
 * method {@link jakarta.ws.rs.Path} annotation. Optionally, {@link PathParam} and {@link QueryParam} parameters could
 * be configured by providing non-null values.
 * <p>
 * Limitation: this will work only with methods with DIRECTLY applied annotations: neither implemented interface method
 * (when annotations only on interface) nor overridden method would work.
 *
 * @author Vyacheslav Rusakov
 * @since 21.09.2025
 */
public final class RestCallAnalyzer {

    private RestCallAnalyzer() {
    }

    /**
     * Configure rest client by direct resource method call.
     * <p>
     * Internally, javassist proxy is used to intercept method call.
     * <p>
     * Limitation: this will work only with methods with DIRECTLY applied annotations: neither implemented interface
     * method (when annotations only on interface) nor overridden method would work.
     *
     * @param client           rest client instance
     * @param injectorProvider injector provider used for {@link jakarta.ws.rs.ext.ParamConverter} search for
     *                         rest method call analysis arguments conversion
     * @param method           consumer with a required method call inside
     * @param body             body object (could be null)
     * @param debug            print analysis report to console
     * @param <T>              resource type
     * @return pre-configured builder
     */
    @SuppressWarnings("PMD.SystemPrintln")
    public static <T> TestClientRequestBuilder configure(final ResourceClient<T> client, @Nullable final Provider<Injector> injectorProvider, final Caller<T> method, @Nullable final Object body, final boolean debug) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Resolve sub resource mapping path from lookup method.
     *
     * @param type   resource type
     * @param method lookup method caller
     * @param <T>    resource type
     * @return lookup method path
     */
    public static <T> String getSubResourcePath(final Class<T> type, final Caller<T> method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
