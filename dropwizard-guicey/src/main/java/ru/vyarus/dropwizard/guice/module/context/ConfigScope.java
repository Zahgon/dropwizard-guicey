package ru.vyarus.dropwizard.guice.module.context;

import ru.vyarus.dropwizard.guice.bundle.GuiceyBundleLookup;
import ru.vyarus.dropwizard.guice.hook.GuiceyConfigurationHook;
import ru.vyarus.dropwizard.guice.module.context.info.ItemId;
import ru.vyarus.dropwizard.guice.module.installer.scanner.ClasspathScanner;
import java.util.Arrays;

/**
 * Enum with type constants used for marking special configuration scopes. Guicey bundles are also
 * scopes: all items registered by guicey bunlde is scoped with bundle type.
 * <p>
 * Scope represents configuration source (configuration entry point). Because bundle could be installed multiple
 * times - it would multiple scopes with the same class and to identify scopes special abstraction is used:
 * {@link ItemId}:combination of type + instance identity.
 *
 * @author Vyacheslav Rusakov
 * @since 16.04.2018
 */
public enum ConfigScope {

    /**
     * Application scope: everything registered directly in guice bundle's builder.
     */
    Application(io.dropwizard.core.Application.class),
    /**
     * Lookup scope contains all bundles, resolved with lookup mechanism.
     */
    BundleLookup(GuiceyBundleLookup.class),
    /**
     * Everything resolved with classpath scan.
     */
    ClasspathScan(ClasspathScanner.class),
    /**
     * All configurations done by {@link GuiceyConfigurationHook} (most likely in integration tests).
     */
    Hook(GuiceyConfigurationHook.class),
    /**
     * WARNING: guicey bundle scope is bundle class itself. Constant is useless for direct usage!
     * It was added just for completeness of context recognition logic (see {@link #recognize(Class)})
     * and to indicate all possible scopes.
     */
    GuiceyBundle(ru.vyarus.dropwizard.guice.module.installer.bundle.GuiceyBundle.class),
    /**
     * WARNING: dropwizard bundle scope is bundle class itself. Constant is useless for direct usage!
     * It was added just for completeness of context recognition logic (see {@link #recognize(Class)})
     * and to indicate all possible scopes.
     */
    DropwizardBundle(io.dropwizard.core.ConfiguredBundle.class),
    /**
     * WARNING: binding extension scope is guice module name itself (not direct module, but topmost registered
     * module - visible in configuration). It was added just for completeness of context recognition logic
     * (see {@link #recognize(Class)}) and to indicate all possible scopes.
     */
    Module(com.google.inject.Module.class),
    /**
     * Special scope for optional extensions automatic disabling (when no matching installer available). Extra
     * scope is required to differentiate automatic disabling from manual.
     */
    OptionalExtensionDisable(OptionalExtensionDisablerScope.class);

    private final Class<?> type;

    ConfigScope(final Class<?> type) {
        this.type = type;
    }

    /**
     * @return class used for special scope identification
     */
    public Class<?> getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return scope key
     */
    public ItemId getKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Useful for hiding all special scopes except one in diagnostic report.
     *
     * @param scope scope to exclude
     * @return all special scopes except provided
     */
    public static Class[] allExcept(final ConfigScope scope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Shortcut for {@link #recognize(Class)}.
     *
     * @param id scope key
     * @return recognized scope type
     */
    public static ConfigScope recognize(final ItemId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Scope recognition logic may be used in configuration analyzers to easily detect item scope.
     *
     * @param type type to recognize scope
     * @return recognized scope
     * @throws IllegalStateException is scope is not recognizable
     */
    public static ConfigScope recognize(final Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
