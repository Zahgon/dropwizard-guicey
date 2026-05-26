package ru.vyarus.guicey.gsp.app;

import com.google.common.collect.LinkedHashMultimap;
import com.google.common.collect.Multimap;
import io.dropwizard.core.Configuration;
import io.dropwizard.views.common.ViewConfigurable;
import io.dropwizard.views.common.ViewRenderer;
import ru.vyarus.dropwizard.guice.module.installer.bundle.GuiceyEnvironment;
import ru.vyarus.guicey.gsp.app.asset.AssetSources;
import ru.vyarus.guicey.gsp.app.ext.ExtendedConfiguration;
import ru.vyarus.guicey.gsp.app.rest.mapping.ViewRestSources;
import ru.vyarus.guicey.gsp.views.ViewRendererConfigurationModifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import static com.google.common.base.Preconditions.checkArgument;
import static com.google.common.base.Preconditions.checkState;

/**
 * Global configuration object shared by all server page bundles. Contains configuration for global views creation.
 * Object used internally by {@link ru.vyarus.guicey.gsp.ServerPagesBundle}.
 *
 * @author Vyacheslav Rusakov
 * @since 06.12.2018
 */
public class ServerPagesGlobalState {

    private final List<String> names = new ArrayList<>();

    private final List<ServerPagesApp> apps = new ArrayList<>();

    private final List<ViewRenderer> renderers = new ArrayList<>();

    private final Multimap<String, ViewRendererConfigurationModifier> configModifiers = LinkedHashMultimap.create();

    // app name -- asset locations collector
    private final Map<String, AssetSources> assetExtensions = new HashMap<>();

    // app name -- view rest prefix collector
    private final Map<String, ViewRestSources> restExtensions = new HashMap<>();

    // app delayed extensions
    private final List<ExtendedConfiguration> delayedExtensions = new ArrayList<>();

    private ViewConfigurable<Configuration> configurable;

    private boolean printConfig;

    @SuppressWarnings("PMD.AvoidFieldNameMatchingMethodName")
    private Map<String, Map<String, String>> viewsConfig;

    private boolean locked;

    /**
     * Register application globally.
     *
     * @param app server pages application
     */
    public void register(final ServerPagesApp app) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return list of created server page applications
     */
    public List<ServerPagesApp> getApps() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return view renderers to use (for global views configuration)
     */
    public List<ViewRenderer> getRenderers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return final views configuration or null if not yet initialized
     */
    public Map<String, Map<String, String>> getViewsConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param viewsConfig final views config
     * @return provided view config
     */
    public Map<String, Map<String, String>> viewsConfig(final Map<String, Map<String, String>> viewsConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Specifies additional template engines support (main engines are resolved with lookup).
     * Duplicates are removed automatically.
     *
     * @param renderers additional view renderers
     */
    public void addRenderers(final ViewRenderer... renderers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return dropwizard views configuration binding to use (for global views configuration)
     */
    public ViewConfigurable<Configuration> getConfigurable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Specifies global views configuration binding (usually from application configuration object).
     * Could be configured only by one bundle in order to simplify configuration.
     *
     * @param configurable dropwizard views configuration binding
     * @param <T>          configuration type
     */
    @SuppressWarnings("unchecked")
    public <T extends Configuration> void setConfigurable(final ViewConfigurable<T> configurable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param name     view renderer name to apply to
     * @param modifier modifier for exact renderer config
     */
    public void addConfigModifier(final String name, final ViewRendererConfigurationModifier modifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return modifiers for global views configuration
     */
    public Multimap<String, ViewRendererConfigurationModifier> getConfigModifiers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true to log global views config (to see how it was modified), false to not log
     */
    public boolean isPrintConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enable global views configuration logging to console.
     */
    public void printConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Called after dropwizard views initialization to prevent configuration after initialization.
     */
    public void lock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true if global configuration locked, false otherwise
     */
    public boolean isLocked() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Register, possibly delayed, application configuration.
     *
     * @param ext application extensions configuration
     */
    public void extendApp(final ExtendedConfiguration ext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Apply all configured extensions. Must be called just before applications initialization (the latest moment).
     *
     * @param environment environment
     */
    public void applyDelayedExtensions(final GuiceyEnvironment environment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param app application name
     * @return registered asset extensions
     */
    public AssetSources getAssetExtensions(final String app) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param app application name
     * @return registered asset extensions
     */
    public ViewRestSources getViewExtensions(final String app) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void checkLocked() {
        checkState(!locked, "Global initialization already performed");
    }

    private void checkAppNotInitialized(final String app) {
        // if application itself is already registered check its not initialized (extension could be applied)
        for (ServerPagesApp spa : apps) {
            if (spa.name.equals(app)) {
                checkState(!spa.isStarted(), "Can't extend already initialized server pages application %s", app);
                break;
            }
        }
    }
}
