package ru.vyarus.dropwizard.guice.url.resource;

import com.google.common.collect.LinkedHashMultimap;
import com.google.common.collect.Multimap;
import org.glassfish.jersey.uri.internal.JerseyUriBuilder;
import org.jspecify.annotations.Nullable;
import ru.vyarus.dropwizard.guice.module.installer.util.PathUtils;
import java.net.URI;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Resource path params builder. Allows path and query params declaration.
 * Used as the last step for {@link ru.vyarus.dropwizard.guice.url.RestPathBuilder} (to hide other path-modifying
 * methods).
 */
public abstract class ResourceParamsBuilder {

    /**
     * Path builder.
     */
    protected final JerseyUriBuilder builder = new JerseyUriBuilder();

    /**
     * Path parameters map.
     */
    protected final Map<String, Object> pathParams = new HashMap<>();

    /**
     * Construct a builder.
     *
     * @param basePath optional base path (to prepend)
     */
    @SuppressWarnings("PMD.ConstructorCallsOverridableMethod")
    public ResourceParamsBuilder(@Nullable final String basePath) {
        if (basePath != null) {
            applyPath(PathUtils.normalizeAbsolutePath(basePath));
        }
    }

    /**
     * Apply path parameter.
     *
     * @param name  parameter name
     * @param value parameter value
     * @return builder instance for chained calls
     */
    public ResourceParamsBuilder pathParam(final String name, final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Apply query parameter.
     * <p>
     * Note: jersey api supports multiple query parameters with the same name (in this case multiple parameters
     * added).
     *
     * @param name   parameter name
     * @param values one or more parameter values (array for multiple values)
     * @return builder instance for chained calls
     */
    public ResourceParamsBuilder queryParam(final String name, final Object... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Apply matrix parameter.
     * <p>
     * Note: jersey api supports multiple matrix parameters with the same name (in this case multiple parameters
     * added).
     *
     * @param name   parameter name
     * @param values one or more parameter values (array for multiple values)
     * @return builder instance for chained calls
     */
    public ResourceParamsBuilder matrixParam(final String name, final Object... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return path with preserved path parameters placeholders
     */
    public String buildTemplate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return path with resolved path parameters
     */
    public String build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Useful for resource redirects: ({@code Response.sendRedirect(builder...buildUri()).build()}).
     *
     * @return uri from configured path (with resolved variables)
     */
    public URI buildUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Apply path containing query parameters. Manual parsing is required because otherwise query paramteres
     * would be incorrectly encoded.
     *
     * @param path path (possibly with query parameters) with possible string format placeholders (%s)
     * @param args optional path parameters placeholders (String.format() arguments)
     */
    protected void applyPath(final String path, final Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
