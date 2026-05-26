package ru.vyarus.dropwizard.guice.test.builder;

import com.google.common.base.Preconditions;
import io.dropwizard.configuration.ConfigurationSourceProvider;
import io.dropwizard.core.Application;
import io.dropwizard.core.Configuration;
import io.dropwizard.testing.ConfigOverride;
import jakarta.annotation.Nullable;
import ru.vyarus.dropwizard.guice.hook.GuiceyConfigurationHook;
import ru.vyarus.dropwizard.guice.test.util.ConfigModifier;
import ru.vyarus.dropwizard.guice.test.util.ConfigOverrideUtils;
import ru.vyarus.dropwizard.guice.test.util.HooksUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

/**
 * Base class for test support objects builders.
 *
 * @param <C> configuration type
 * @param <T> builder type
 * @author Vyacheslav Rusakov
 * @since 20.11.2023
 */
@SuppressWarnings("PMD.AvoidFieldNameMatchingMethodName")
public abstract class BaseBuilder<C extends Configuration, T extends BaseBuilder<C, T>> {

    /**
     * Application class.
     */
    protected final Class<? extends Application<C>> app;

    /**
     * Configuration file path.
     */
    protected String configPath;

    /**
     * Configuration source provider.
     */
    protected ConfigurationSourceProvider configSourceProvider;

    /**
     * Configuration overrides.
     */
    protected final Map<String, Supplier<String>> configOverrides = new HashMap<>();

    /**
     * Configuration modifiers.
     */
    protected final List<ConfigModifier<C>> modifiers = new ArrayList<>();

    /**
     * Configuration instance (instead of file).
     */
    protected C configObject;

    /**
     * Configuration overrides property prefix.
     */
    protected String propertyPrefix;

    /**
     * Rest context mapping.
     */
    protected String restMapping;

    /**
     * Create builder.
     *
     * @param app application class
     */
    public BaseBuilder(final Class<? extends Application<C>> app) {
        this.app = app;
    }

    /**
     * Must not be used if {@link #config(io.dropwizard.core.Configuration)} used.
     *
     * @param path configuration file path
     * @return builder instance for chained calls
     */
    public T config(@Nullable final String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Use configuration instance instead of configuration parsing from yaml file. When this is used, other
     * configuration options must not be used (they can't be used, and an error would be thrown indicating incorrect
     * usage).
     *
     * @param config pre-initialized configuration object
     * @return builder instance for chained calls
     */
    public T config(@Nullable final C config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Must not be used if {@link #config(io.dropwizard.core.Configuration)} used.
     *
     * @param provider configuration source provider
     * @return builder instance for chained calls
     */
    public T configSourceProvider(@Nullable final ConfigurationSourceProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Must not be used if {@link #config(io.dropwizard.core.Configuration)} used.
     *
     * @param overrides config override values (in format "path: value")
     * @return builder instance for chained calls
     * @see #configModifiers(ru.vyarus.dropwizard.guice.test.util.ConfigModifier[])
     */
    public T configOverrides(final String... overrides) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Must not be used if {@link #config(io.dropwizard.core.Configuration)} used.
     *
     * @param override config override value (in format "path: value")
     * @return builder instance for chained calls
     * @see #configModifiers(ru.vyarus.dropwizard.guice.test.util.ConfigModifier[])
     */
    public T configOverride(@Nullable final String override) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Must not be used if {@link #config(io.dropwizard.core.Configuration)} used.
     *
     * @param key   configuration path
     * @param value overriding value
     * @return builder instance for chained calls
     * @see #configModifiers(ru.vyarus.dropwizard.guice.test.util.ConfigModifier[])
     */
    public T configOverride(final String key, final String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Must not be used if {@link #config(io.dropwizard.core.Configuration)} used.
     *
     * @param key   configuration path
     * @param value overriding value provider
     * @return builder instance for chained calls
     */
    public T configOverride(final String key, final Supplier<String> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configuration modifier is an alternative for configuration override, which is limited for simple
     * property types (for example, a collection could not be overridden).
     * <p>
     * Modifier is called before application run phase. Only logger configuration is applied at this moment (and so you
     * can't change it). Modifier would work with both yaml ({@link #config(String)}) and instance
     * ({@link #config(io.dropwizard.core.Configuration)}) based configurations.
     * <p>
     * Method supposed to be used with lambdas and so limited for application configuration class.
     * For generic configurations (based on configuration subclass or raw {@link io.dropwizard.core.Configuration})
     * use {@link #configModifiers(Class[])}.
     *
     * @param modifiers configuration modifiers
     * @return builder instance for chained calls
     */
    @SafeVarargs
    public final T configModifiers(final ConfigModifier<C>... modifiers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configuration modifier is an alternative for configuration override, which is limited for simple
     * property types (for example, a collection could not be overridden).
     * <p>
     * Modifier is called before application run phase. Only logger configuration is applied at this moment (and so you
     * can't change it). Modifier would work with both yaml ({@link #config(String)}) and instance
     * ({@link #config(io.dropwizard.core.Configuration)}) based configurations.
     * <p>
     * Method is useful for generic modifiers (based on configuration subclass or raw
     * {@link io.dropwizard.core.Configuration}).
     *
     * @param modifiers configuration modifiers
     * @return builder instance for chained calls
     */
    @SafeVarargs
    public final T configModifiers(final Class<? extends ConfigModifier<? extends Configuration>>... modifiers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Dropwizard stored all provided configuration overriding values as system properties with provided prefix
     * (or "dw." by default). If multiple tests run concurrently, they would collide on using the same system
     * properties. It is preferred to specify test-unique prefix.
     *
     * @param prefix configuration override properties prefix
     * @return builder instance for chained calls
     */
    public T propertyPrefix(@Nullable final String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Shortcut for hooks registration (method simply immediately registers provided hooks).
     *
     * @param hooks hook classes to install (nulls not allowed)
     * @return builder instance for chained calls
     */
    @SafeVarargs
    public final T hooks(final Class<? extends GuiceyConfigurationHook>... hooks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Shortcut for hooks registration (method simply immediately registers provided hooks).
     *
     * @param hooks hooks to install (nulls allowed)
     * @return builder instance for chained calls
     */
    public T hooks(final GuiceyConfigurationHook... hooks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Collect configuration overrides objects.
     *
     * @param prefix custom configuration overrides prefix
     * @return configuration overrides
     */
    protected ConfigOverride[] prepareOverrides(final String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Specifies rest mapping path. This is the same as specifying direct config override
     * {@code "server.rootMapping: /something/*"}. Specified value would be prefixed with "/" and, if required
     * "/*" applied at the end. So it would be correct to specify {@code restMapping = "api"} (actually set value
     * would be "/api/*").
     * <p>
     * This option is only intended to simplify cases when custom configuration file is not yet used in tests
     * (usually early PoC phase). It allows you to map servlet into application root in test (because rest is no
     * more resided in root). When used with existing configuration file, this parameter will override file definition.
     *
     * @param restMapping rest mapping path
     * @return builder instance for chained calls
     */
    public T restMapping(final String restMapping) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    private T self() {
        return (T) this;
    }
}
