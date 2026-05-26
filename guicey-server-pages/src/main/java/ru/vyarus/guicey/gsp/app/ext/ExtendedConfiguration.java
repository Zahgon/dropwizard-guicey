package ru.vyarus.guicey.gsp.app.ext;

import com.google.common.base.Preconditions;
import ru.vyarus.dropwizard.guice.module.installer.bundle.GuiceyEnvironment;
import ru.vyarus.guicey.gsp.app.asset.AssetSources;
import ru.vyarus.guicey.gsp.app.rest.mapping.ViewRestSources;

/**
 * Gsp application extension object. Contains both direct and delayed configurations. Delayed configuration
 * will be applied just before gsp application initialization (after guice context startup).
 *
 * @author Vyacheslav Rusakov
 * @since 26.12.2019
 */
public class ExtendedConfiguration {

    private final String name;

    private final AssetSources assets = new AssetSources();

    private final ViewRestSources views = new ViewRestSources();

    private DelayedConfigurationCallback delayedConfigCallback;

    /**
     * Create configuration.
     *
     * @param name application name
     */
    public ExtendedConfiguration(final String name) {
        this.name = name;
    }

    /**
     * @param callback delayed configuration callback
     */
    public void setDelayedCallback(final DelayedConfigurationCallback callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Apply delayed configuration, if registered.
     *
     * @param environment environment
     */
    public void configure(final GuiceyEnvironment environment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return target application name
     */
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return assets extensions
     */
    public AssetSources getAssets() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return views extensions
     */
    public ViewRestSources getViews() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
