package ru.vyarus.dropwizard.guice.debug.report.tree;

import ru.vyarus.dropwizard.guice.module.context.ConfigItem;
import ru.vyarus.dropwizard.guice.module.context.info.ItemInfo;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;

/**
 * Configuration tree reporting configuration. Tree configuration is based on restriction: by default everything is
 * showed and additional configuration could only reduce displayed items. Configuration could be performed in
 * chained fashion:
 * <pre><code>
 *     TreeConfig config = new TreeConfig()
 *          .hideScopes(CoreInstallersBundle.class)
 *          .hideModules()
 *          .hideDisables()
 * </code></pre>
 *
 * @author Vyacheslav Rusakov
 * @see ContextTreeRenderer for usage
 * @since 17.07.2016
 */
public final class ContextTreeConfig {

    private final Set<ConfigItem> items = EnumSet.noneOf(ConfigItem.class);

    private final Set<Class<?>> scopes = new HashSet<>();

    private boolean disables;

    private boolean notUsedInstallers;

    private boolean duplicateRegistrations;

    private boolean emptyBundles;

    /**
     * @return set with item type to avoid printing or empty set
     */
    public Set<ConfigItem> getHiddenItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return set of scopes to avoid printing or empty set
     */
    public Set<Class<?>> getHiddenScopes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true to hide disable mentions, false otherwise
     */
    public boolean isHideDisables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true to hide installers which did not install any extensions, false otherwise
     */
    public boolean isHideNotUsedInstallers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true to hide duplicate items registrations, false otherwise
     */
    public boolean isHideDuplicateRegistrations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true to avoid showing empty bundles, false to always show bundles
     */
    public boolean isHideEmptyBundles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Hide guice modules registrations.
     *
     * @return config instance for chained calls
     */
    public ContextTreeConfig hideModules() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Hide installers registrations.
     *
     * @return config instance for chained calls
     */
    public ContextTreeConfig hideInstallers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Hide extensions registrations.
     *
     * @return config instance for chained calls
     */
    public ContextTreeConfig hideExtensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Hide commands registrations (commands registered only by classpath scan).
     *
     * @return config instance for chained calls
     */
    public ContextTreeConfig hideCommands() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Hide some scopes from report.
     * <p>
     * Warning: this can remove entire subtrees (for example, by hiding bundle which installs other bundles)
     * <p>
     * For showing only one special scope use
     * {@link ru.vyarus.dropwizard.guice.module.context.ConfigScope#allExcept(
     * ru.vyarus.dropwizard.guice.module.context.ConfigScope)}.
     *
     * @param avoid scopes to avoid printing
     * @return config instance for chained calls
     * @see ItemInfo#getRegisteredBy() for more info about scopes
     */
    public ContextTreeConfig hideScopes(final Class<?>... avoid) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Hide disable mentions.
     *
     * @return config instance for chained calls
     */
    public ContextTreeConfig hideDisables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Hides installers, which was not used (no extensions installed by this installer).
     *
     * @return config instance for chained calls
     */
    public ContextTreeConfig hideNotUsedInstallers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * By default, duplicate registrations are shown with "IGNORED" marker. Hiding duplicates removes these lines
     * from report.
     *
     * @return config instance for chained calls
     */
    public ContextTreeConfig hideDuplicateRegistrations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * By default, if bundle does not contain registrations (or all registrations were filtered by
     * config) bundle is still shown (as leaf, without subtree). This option hides such visually "empty" bundles.
     *
     * @return config instance for chained calls
     */
    public ContextTreeConfig hideEmptyBundles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
