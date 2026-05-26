package ru.vyarus.dropwizard.guice.module.context;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.common.collect.LinkedHashMultimap;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import com.google.inject.Injector;
import io.dropwizard.core.Application;
import io.dropwizard.core.Configuration;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;
import io.dropwizard.lifecycle.Managed;
import jakarta.inject.Provider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.vyarus.dropwizard.guice.module.context.option.Options;
import ru.vyarus.dropwizard.guice.module.installer.util.StackUtils;
import ru.vyarus.dropwizard.guice.module.yaml.ConfigurationTree;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * Application-wide shared state assumed to be used in the configuration phase. For example,
 * in complex cases when bundles must share some global state (otherwise it would require to maintain
 * some {@link ThreadLocal} field in a bundle). But other cases could arise too. Intended to be used for very rare
 * cases: use it only if you can't avoid shared state in configuration time (for example, like the guicey gsp bundle,
 * which requires global configuration, accessible by multiple bundles).
 * <p>
 * Internally, guicey use it to store created {@link com.google.inject.Injector} and make it available statically
 * (see {@link ru.vyarus.dropwizard.guice.injector.lookup.InjectorLookup}).
 * <p>
 * Universal sharing place should simplify testing in the future: if a new global state appeared, there would be no
 * need to reset anything in tests (to clear state, for example, on testing errors). One "dirty" place to replace
 * all separate hacks.
 * <p>
 * Shared state could be accessed statically with {@link #get(Application)}, or within
 * {@link ru.vyarus.dropwizard.guice.module.installer.bundle.GuiceyBundle}. Guicey hooks could use
 * {@link ru.vyarus.dropwizard.guice.GuiceBundle.Builder#withSharedState(java.util.function.Consumer)} to
 * access application state. Alternatively, dropwizard {@link Environment} may be used for resolution:
 * {@link #get(Environment)}.
 * <p>
 * During startup shared state instance could be obtained directly as {@link #getStartupInstance()}, but only
 * from application main thread. This might be required for places where neither application nor environment
 * object available. After guice bundle's run method finishes, startup instance is unlinked.
 * <p>
 * Classes are used as state keys to simplify usage (shared object class is the key).
 * Shared value could be set only once (to prevent complex situations with state substitutions). It is advised
 * to initialize shared value only in initialization phase (to avoid potential static access errors).
 * <p>
 * If stored state object implements {@link AutoCloseable} it will be automatically closed on application shutdown
 * (which is closed in most cases under tests). This is mostly useful to guarantee resource cleanup after the test
 * (when it can't be managed directly).
 * <p>
 * Objects available in shared state by default: {@link io.dropwizard.core.setup.Bootstrap},
 * {@link io.dropwizard.core.Configuration}, {@link Environment},
 * {@link ru.vyarus.dropwizard.guice.module.yaml.ConfigurationTree}, {@link com.google.inject.Injector},
 * {@link ru.vyarus.dropwizard.guice.module.context.option.Options} (see shortcut instance methods).
 * <p>
 * To debug shared state access use {@link #getAccessReport()}
 * (or {@link ru.vyarus.dropwizard.guice.GuiceBundle.Builder#printSharedStateUsage()}).
 *
 * @author Vyacheslav Rusakov
 * @since 26.09.2019
 */
@SuppressWarnings({ "rawtypes", "PMD.CouplingBetweenObjects", "PMD.GodClass", "PMD.TooManyMethods" })
public class SharedConfigurationState {

    /**
     * Attribute name used to store application instance in application context attributes.
     */
    public static final String CONTEXT_APPLICATION_PROPERTY = "guicey.context.application";

    private static final Map<Application, SharedConfigurationState> STATE = Maps.newConcurrentMap();

    /**
     * During application startup all initialization performed in the single thread, and so it is possible
     * to reference shared state instance with a simple static call. This is required because in some cases,
     * neither Application nor Environment objects are accessible (e.g., BindingInstaller, BundlesLookup).
     */
    private static final ThreadLocal<SharedConfigurationState> STARTUP_INSTANCE = new ThreadLocal<>();

    private final Logger logger = LoggerFactory.getLogger(SharedConfigurationState.class);

    // string used as key to workaround potential problems with different class loaders
    private final Map<String, Object> state = new LinkedHashMap<>();

    // put calls
    private final Map<String, String> statePopulationTrack = new LinkedHashMap<>();

    // get calls (including misses)
    private final Multimap<String, String> stateAccessTrack = LinkedHashMultimap.create();

    // listener registration (to show state delayed access correctly)
    private final Map<Consumer, String> listenersTrack = new LinkedHashMap<>();

    // reactive values
    // NOTE: no validation for not called listeners to allow optional reactive states
    private final Multimap<String, Consumer> listeners = LinkedHashMultimap.create();

    private Application application;

    /**
     * Create state.
     */
    public SharedConfigurationState() {
        // make shared state accessible during startup in all places
        STARTUP_INSTANCE.set(this);
    }

    /**
     * Note: although class is used for key, actual value is stored with full class name string.
     * So classes, loaded from different class loaders will lead to the same value.
     *
     * @param key shared object key
     * @param <V> shared object type
     * @return value or null
     */
    public <V> V get(final Class<V> key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Special string-based state access for revising state with {@link #getKeys()}.
     *
     * @param key state key
     * @param <V> value type
     * @return state value or null
     */
    @SuppressWarnings("unchecked")
    public <V> V get(final String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get value or declare default if value not set yet.
     *
     * @param key          shared object key
     * @param defaultValue default shared object provider
     * @param <V>          shared object type
     * @return stored or default (just stored) value
     */
    public <V> V get(final Class<V> key, final Supplier<V> defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Shortcut for {@link #get(Class)} to immediately fail if value not set. Supposed to be used by shared state
     * consumers (to validate situations when value must exist for sure).
     *
     * @param key     shared object key
     * @param message exception message (could use {@link String#format(String, Object...)} placeholders)
     * @param args    placeholder arguments for error message
     * @param <V>     shared object type
     * @return stored object (never null)
     * @throws IllegalStateException if value isn't set
     */
    public <V> V getOrFail(final Class<V> key, final String message, final Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reactive shared value access: if value already available action called immediately, otherwise action would
     * be called when value set (note that value could be set only once).
     * <p>
     * Note: listener would not be called if the state is never set. This assumed to be used for optional state cases.
     *
     * @param key    shared object key
     * @param action action to execute when value would be set
     * @param <V>    value type
     */
    public <V> void whenReady(final Class<V> key, final Consumer<V> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ---- providers for common objects
    /**
     * Options access object is always available.
     *
     * @return options access object
     */
    public Options getOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Bootstrap object is available since guice bundle initialization start. It will not be available for
     * hooks (because hooks processed before guice bundle initialization call - no way to get boostrap reference).
     *
     * @param <C> configuration type
     * @return bootstrap instance provider (would fail if called too early)
     */
    @SuppressWarnings("unchecked")
    public <C extends Configuration> Provider<Bootstrap<C>> getBootstrap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Application object is available since guice bundle initialization start.
     *
     * @param <C> configuration type
     * @return application instance provider (would fail if called too early)
     */
    @SuppressWarnings("unchecked")
    public <C extends Configuration> Provider<Application<C>> getApplication() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Environment instance is available since guice bundle run.
     *
     * @return environment instance provider (would fail if called too early)
     */
    public Provider<Environment> getEnvironment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configuration instance is available since guice bundle run.
     *
     * @param <C> configuration type
     * @return configuration instance provider (would fail if called too early)
     */
    @SuppressWarnings("unchecked")
    public <C extends Configuration> Provider<C> getConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configuration instance is available since guice bundle run.
     *
     * @return configuration tree instance provider (would fail if called too early)
     */
    public Provider<ConfigurationTree> getConfigurationTree() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Injector instance is created under guice bundle run.
     *
     * @return configuration instance provider (would fail if called too early)
     * @see ru.vyarus.dropwizard.guice.injector.lookup.InjectorLookup for simpler lookup method
     */
    public Provider<Injector> getInjector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ---- end of common object providers
    /**
     * Assumed to be used to store some configuration during startup. For example, if multiple bundle instances
     * should know of each other - they could use shared state to communicate.
     * <p>
     * Class is used for key to avoid dummy mistakes with strings (in most cases bundle class would be key).
     * But internally string class name is used in order to unify classes from different class loaders.
     * <p>
     * Note: warning will be printed if existing state value is overridden because it is assumed that
     * some global configuration object would be shared once and later all participants will work with the same object.
     *
     * @param key   shared object key
     * @param value shared value (usually configuration object)
     * @param <V>   value type
     */
    @SuppressWarnings("unchecked")
    public <V> void put(final Class<V> key, final V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Note: each key is a full name of registration class.
     *
     * @return all available keys
     */
    public Set<String> getKeys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Clear state for exact application. Normally, state should shut down automatically (as it is a managed object).
     * But in tests with disabled lifecycle this will not happen and so cleanup must be manual.
     *
     * @see SharedConfigurationState#clear() to remove all states (for tests)
     */
    @VisibleForTesting
    public void shutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Called on initialization phase to assign registry instance to application (to be able to statically
     * reference registry).
     *
     * @param application application instance
     */
    protected void assignTo(final Application application) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Called on run phase to assign to application lifecycle and listen for shutdown.
     *
     * @param environment environment object
     */
    protected void listen(final Environment environment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Called after application startup to cleanup thread local instance. After this moment call to
     * {@link #getStartupInstance()} would lead to exception (since that moment it is not a problem to obtain
     * application or environment instances and resolve state with them).
     */
    protected void forgetStartupInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * During application startup it is not always possible to lookup configuration state with
     * {@link Application} or {@link Environment} objects. For such cases simplified static call can be used.
     * For example, in binding installer call, bundles lookup implementation, hook.
     * <p>
     * IMPORTANT: It will work only during application startup and only from main application thread! Would not be
     * available in application run method (becuase at this point guice bundle is already processed).
     *
     * @return shared configuration state instance
     * @throws java.lang.NullPointerException if called after startup, from non-main thread or before guice bundle
     *                                        registration (too early).
     */
    public static SharedConfigurationState getStartupInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Static lookup for registry value.
     *
     * @param application application instance
     * @param key         shared object key
     * @param <V>         shared object key
     * @return value optional
     */
    public static <V> Optional<V> lookup(final Application application, final Class<V> key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Static lookup for registry value by environment instance.
     *
     * @param environment dropwizard environment object
     * @param key         shared object key
     * @param <V>         shared object key
     * @return value optional
     */
    public static <V> Optional<V> lookup(final Environment environment, final Class<V> key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Shortcut for {@link #lookup(Application, Class)} to immediately fail if value is not available.
     *
     * @param application application instance
     * @param key         shared object key
     * @param message     exception message (could use {@link String#format(String, Object...)} placeholders)
     * @param args        placeholder arguments for error message
     * @param <V>         shared object type
     * @return value (never null)
     * @throws IllegalStateException if value not available
     */
    public static <V> V lookupOrFail(final Application application, final Class<V> key, final String message, final Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Shortcut for {@link #lookup(Environment, Class)} to immediately fail if value is not available.
     *
     * @param environment environment instance
     * @param key         shared object key
     * @param message     exception message (could use {@link String#format(String, Object...)} placeholders)
     * @param args        placeholder arguments for error message
     * @param <V>         shared object type
     * @return value (never null)
     * @throws IllegalStateException if value not available
     */
    public static <V> V lookupOrFail(final Environment environment, final Class<V> key, final String message, final Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Shortcut for {@link #lookup(Application, Class)} to get ot initialize shared state value.
     *
     * @param application application instance
     * @param key         shared object key
     * @param defSupplier default value supplier (used when state is not exists to initialize it)
     * @param <V>         shared object type
     * @return value (never null)
     * @throws IllegalStateException if value not available
     */
    public static <V> V lookupOrCreate(final Application application, final Class<V> key, final Supplier<V> defSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Shortcut for {@link #lookup(Environment, Class)}  to get ot initialize shared state value.
     *
     * @param environment environment instance
     * @param key         shared object key
     * @param defSupplier default value supplier (used when state is not exists to initialize it)
     * @param <V>         shared object type
     * @return value (never null)
     * @throws IllegalStateException if value not available
     */
    public static <V> V lookupOrCreate(final Environment environment, final Class<V> key, final Supplier<V> defSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Static lookup for entire application registry.
     *
     * @param application application instance
     * @return optional of application registry (may be empty if called too early or too late)
     */
    @SuppressWarnings("checkstyle:OverloadMethodsDeclarationOrder")
    public static Optional<SharedConfigurationState> get(final Application application) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Static lookup for entire application registry by environment instance.
     *
     * @param environment environment instance
     * @return optional of application registry (may be empty if called too early or too late)
     */
    public static Optional<SharedConfigurationState> get(final Environment environment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Shortcut for {@link #get(Application)} to immediately fail if registry is not available.
     *
     * @param application application instance
     * @param message     exception message (could use {@link String#format(String, Object...)} placeholders)
     * @param args        placeholder arguments for error message
     * @return registry (never null)
     * @throws IllegalStateException if no state is associated with application yet
     */
    @SuppressWarnings("checkstyle:OverloadMethodsDeclarationOrder")
    public static SharedConfigurationState getOrFail(final Application application, final String message, final Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Shortcut for {@link #get(Environment)} to immediately fail if registry is not available.
     *
     * @param environment environment instance
     * @param message     exception message (could use {@link String#format(String, Object...)} placeholders)
     * @param args        placeholder arguments for error message
     * @return registry (never null)
     * @throws IllegalStateException if no state is associated with application yet
     */
    @SuppressWarnings("checkstyle:OverloadMethodsDeclarationOrder")
    public static SharedConfigurationState getOrFail(final Environment environment, final String message, final Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Clears stored injectors references. Normally shouldn't be used at all, because managed object will detect
     * application shutdown and remove assigned state (for example, when used DropwizardAppRule or GuiceyAppRule).
     * <p>
     * May be useful in tests, when application was not shut down properly (but just to clear memory).
     * <p>
     * WARNING: calling this method while application is working may cause incorrect behaviour.
     */
    @VisibleForTesting
    public static void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Could be useful only in tests in order to validate possibly stale applications.
     *
     * @return number of registered contexts
     */
    @VisibleForTesting
    public static int statesCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Shows all objects in state with a link to assignment source and all state access attempts (success or misses).
     *
     * @return shared state usage report
     */
    public String getAccessReport() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String renderKey(final String key) {
        final int lastDot = key.lastIndexOf('.');
        return key.substring(lastDot + 1) + " (" + key.substring(0, lastDot) + ")";
    }

    /**
     * Remove global registration on shutdown. This is actually not important for real application.
     * Only could be sensible in tests when many application instances could be created (and not released without
     * this hook).
     */
    private static class RegistryShutdown implements Managed {

        private final SharedConfigurationState state;

        protected RegistryShutdown(final SharedConfigurationState state) {
            this.state = state;
        }

        @Override
        public void stop() throws Exception {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
