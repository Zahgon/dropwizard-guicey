package ru.vyarus.dropwizard.guice.module.yaml.bind;

import com.google.inject.internal.Annotations;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import static com.google.common.base.Preconditions.checkNotNull;

/**
 * Utility class for using {@link Config} annotation as guice bindings qualifier.
 * Supposed internal usage only ({@link ru.vyarus.dropwizard.guice.module.yaml.bind.ConfigBindingModule}).
 * <p>
 * Implementation is the same as core guice's {@code com.google.inject.name.NamedImpl}.
 *
 * @author Vyacheslav Rusakov
 * @since 05.05.2018
 */
public class ConfigImpl implements Config, Serializable {

    private static final long serialVersionUID = 0;

    /**
     * Value.
     */
    private final String val;

    /**
     * Create configuration qualifier.
     *
     * @param val qualifier value
     */
    public ConfigImpl(final String val) {
        this.val = checkNotNull(val, "name");
    }

    @Override
    public String value() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(final Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Class<? extends Annotation> annotationType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
