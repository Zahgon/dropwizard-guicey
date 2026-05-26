package ru.vyarus.dropwizard.guice.url.model.param;

import jakarta.ws.rs.ext.ParamConverter;
import org.glassfish.jersey.model.Parameter;
import java.lang.reflect.Method;

/**
 * Wrapper for jersey {@link org.glassfish.jersey.model.Parameter} with additional information about declaration
 * context. Additional information is required for reporting and filtering (e.g. in case of sub-resource calls
 * parameters could be mixed from sub resource lookup method and resource method call).
 *
 * @author Vyacheslav Rusakov
 * @since 18.12.2025
 */
public class ParameterSource {

    private final Parameter parameter;

    private final Object value;

    private final Class<?> resource;

    private final Method method;

    private final int argumentPosition;

    private Class<ParamConverter<?>> usedConverter;

    /**
     * Create parameter source.
     *
     * @param parameter        jersey parameter
     * @param value            provided value (from argument or bean field)
     * @param resource         resource class
     * @param method           resource method
     * @param argumentPosition argument position (for bean param - bean position)
     */
    public ParameterSource(final Parameter parameter, final Object value, final Class<?> resource, final Method method, final int argumentPosition) {
        this.parameter = parameter;
        this.value = value;
        this.resource = resource;
        this.method = method;
        this.argumentPosition = argumentPosition;
    }

    /**
     * @return jersey parameter instance (could be used for conversions)
     */
    public Parameter getParameter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return user provided value (argument or bean param field value)
     */
    public Object getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return resource class
     */
    public Class<?> getResource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return source method
     */
    public Method getMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return method argument number
     */
    public int getArgumentPosition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return applied converter or null
     */
    public Class<ParamConverter<?>> getUsedConverter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param usedConverter register used converter
     */
    public void setUsedConverter(final Class<ParamConverter<?>> usedConverter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return parameter type
     */
    public Parameter.Source getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return parameter name or null for entity
     */
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true if it's a bean parameter source
     */
    public boolean isBeanParam() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Used for multipart params and urlencoded forms multimap which must be handled manually. Such sources
     * could only be used for debug reports (not for conversion).
     *
     * @return true if only declaration source is contained
     */
    public boolean isSourceOnly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("PMD.UseStringBufferForStringAppends")
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
