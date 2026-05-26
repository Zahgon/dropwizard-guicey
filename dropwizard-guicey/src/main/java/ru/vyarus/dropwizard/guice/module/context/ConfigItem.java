package ru.vyarus.dropwizard.guice.module.context;

import io.dropwizard.core.ConfiguredBundle;
import ru.vyarus.dropwizard.guice.module.context.info.ItemId;
import ru.vyarus.dropwizard.guice.module.context.info.ItemInfo;
import ru.vyarus.dropwizard.guice.module.context.info.impl.*;
import ru.vyarus.dropwizard.guice.module.installer.bundle.GuiceyBundle;

/**
 * Guicey configurable item types.
 *
 * @author Vyacheslav Rusakov
 * @since 06.07.2016
 */
public enum ConfigItem {

    /**
     * Installer.
     */
    Installer(false),
    /**
     * Extension (everything that is installed by installers (like resource, health check etc).
     */
    Extension(false),
    /**
     * {@link io.dropwizard.core.ConfiguredBundle}. Only bundles registered through guicey api are tracked.
     */
    // NOTE dropwizard bundle goes before guicey bundle because dropwizard bundles are actually register first
    DropwizardBundle(true),
    /**
     * {@link ru.vyarus.dropwizard.guice.module.installer.bundle.GuiceyBundle} or
     * {@link io.dropwizard.core.ConfiguredBundle}
     * Note that guicey bundle installs other items and all of them are tracked too.
     */
    Bundle(true),
    /**
     * Guice module.
     * Note that only direct modules are tracked (if module registered by other guice module in it's configure
     * method it would not be tracked - it's pure guice staff).
     */
    Module(true),
    /**
     * Dropwizard command. Commands could be resolved with classpath scan and installed (by default disabled).
     */
    Command(false);

    private final boolean instanceConfig;

    ConfigItem(final boolean instanceConfig) {
        this.instanceConfig = instanceConfig;
    }

    /**
     * @return true if instances used for configuration, false when configured with class
     */
    public boolean isInstanceConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates info container for configuration item.
     *
     * @param item item instance or item class (for class based configurations)
     * @param <T>  type of required info container
     * @return info container instance
     */
    @SuppressWarnings({ "unchecked", "PMD.ExhaustiveSwitchHasDefault" })
    public <T extends ItemInfoImpl> T newContainer(final Object item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
