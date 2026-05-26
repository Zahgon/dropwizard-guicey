package ru.vyarus.dropwizard.guice.hook;

import com.google.common.base.Stopwatch;
import com.google.common.base.Throwables;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.vyarus.dropwizard.guice.GuiceBundle;
import ru.vyarus.dropwizard.guice.module.context.stat.DetailStat;
import ru.vyarus.dropwizard.guice.module.context.stat.StatsTracker;
import ru.vyarus.dropwizard.guice.module.installer.util.PropertyUtils;
import ru.vyarus.dropwizard.guice.module.installer.util.Reporter;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Extra configuration mechanism to apply external configuration to bundle builder after manual configuration in
 * application class.
 * <p>
 * Supposed to be used for integration tests.
 *
 * @author Vyacheslav Rusakov
 * @see GuiceyConfigurationHook
 * @since 11.04.2018
 */
public final class ConfigurationHooksSupport {

    /**
     * Guiey hooks list system property.
     */
    public static final String HOOKS_PROPERTY = "guicey.hooks";

    private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationHooksSupport.class);

    private static final ThreadLocal<Set<GuiceyConfigurationHook>> HOOKS = new ThreadLocal<>();

    private static final ThreadLocal<Map<String, String>> ALIASES = new ThreadLocal<>();

    private ConfigurationHooksSupport() {
    }

    /**
     * Register hook for current thread. Must be called before application initialization, otherwise will not
     * be used at all.
     *
     * @param hook hook to register
     */
    public static void register(final GuiceyConfigurationHook hook) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Register alias hor hook, loaded from system property. After registration, alias may be used in system
     * property value as shortcut: -Dguicey.hooks=alias,alias2,com.foo.HookFullName.
     *
     * @param alias hook alias name
     * @param hook  hook class
     */
    public static void registerSystemHookAlias(final String alias, final Class<?> hook) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Registered aliases may be used instead of full hook class name in property value.
     *
     * @return registered system hook aliases or empty map
     */
    public static Map<String, String> getSystemHookAliases() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Log registered hook aliases.
     */
    public static void logRegisteredAliases() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Load hooks from "guicey.hooks" system property.
     */
    public static void loadSystemHooks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * May be called to remove improperly registered hooks (registered after context start).
     */
    public static void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Called just after manual application configuration (in application class).
     * Could be used in tests to disable configuration items and (probably) replace them.
     *
     * @param builder just created builder
     * @param stat    stats tracker
     * @return used hooks
     */
    public static Set<GuiceyConfigurationHook> run(final GuiceBundle.Builder builder, final StatsTracker stat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return count of hooks registered in current thread
     */
    public static int count() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
