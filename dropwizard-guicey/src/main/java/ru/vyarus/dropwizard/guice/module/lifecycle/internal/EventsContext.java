package ru.vyarus.dropwizard.guice.module.lifecycle.internal;

import com.google.inject.Injector;
import io.dropwizard.core.Configuration;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;
import org.glassfish.jersey.internal.inject.InjectionManager;
import ru.vyarus.dropwizard.guice.module.context.SharedConfigurationState;
import ru.vyarus.dropwizard.guice.module.context.option.Options;
import ru.vyarus.dropwizard.guice.module.context.stat.StatsTracker;
import ru.vyarus.dropwizard.guice.module.yaml.ConfigurationTree;

/**
 * Context holds references to all objects, available to events.
 *
 * @author Vyacheslav Rusakov
 * @since 25.10.2019
 */
public class EventsContext {

    private final StatsTracker tracker;

    private final Options options;

    private final SharedConfigurationState sharedState;

    private Bootstrap bootstrap;

    private Configuration configuration;

    private ConfigurationTree configurationTree;

    private Environment environment;

    private Injector injector;

    private InjectionManager injectionManager;

    /**
     * Create events context.
     *
     * @param tracker     tracker
     * @param options     options
     * @param sharedState shared state
     */
    public EventsContext(final StatsTracker tracker, final Options options, final SharedConfigurationState sharedState) {
        this.tracker = tracker;
        this.options = options;
        this.sharedState = sharedState;
    }

    /**
     * @param bootstrap bootstrap
     */
    public void setBootstrap(final Bootstrap bootstrap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param configuration configuration
     */
    public void setConfiguration(final Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param configurationTree parsed configuration
     */
    public void setConfigurationTree(final ConfigurationTree configurationTree) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param environment environment
     */
    public void setEnvironment(final Environment environment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param injector injector
     */
    public void setInjector(final Injector injector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param injectionManager injection manager
     */
    public void setInjectionManager(final InjectionManager injectionManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return tracker
     */
    public StatsTracker getTracker() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return options
     */
    public Options getOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return shared state
     */
    public SharedConfigurationState getSharedState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return bootstrap
     */
    public Bootstrap getBootstrap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configuration
     */
    public Configuration getConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return parsed configuration
     */
    public ConfigurationTree getConfigurationTree() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return environment
     */
    public Environment getEnvironment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return injector
     */
    public Injector getInjector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return jersey injection manager
     */
    public InjectionManager getInjectionManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
