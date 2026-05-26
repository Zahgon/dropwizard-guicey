package ru.vyarus.dropwizard.guice.debug.report.yaml;

/**
 * Configuration for configuration bindings report ({@link ConfigBindingsRenderer}).
 *
 * @author Vyacheslav Rusakov
 * @since 13.06.2018
 */
public class BindingsConfig {

    private boolean configurationTree;

    private boolean bindings = true;

    private boolean nullValues;

    private boolean onlyCustomConfigs;

    /**
     * Show visible configuration tree. Note that other options affects tree render.
     *
     * @return config object for chained calls
     */
    public BindingsConfig showConfigurationTree() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Show configuration values tree only without bindings.
     *
     * @return config object for chained calls
     */
    public BindingsConfig showConfigurationTreeOnly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Show paths with null values.
     *
     * @return config object for chained calls
     */
    public BindingsConfig showNullValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Avoid paths from dropwizard {@link io.dropwizard.core.Configuration} class (only custom configuration paths
     * shown).
     *
     * @return config object for chained calls
     */
    public BindingsConfig showCustomConfigOnly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true to print configuration tree, false to avoid
     */
    public boolean isShowConfigurationTree() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true to print bindings, false to avoid (assumed tree is enabled to show only tree)
     */
    public boolean isShowBindings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true to show paths with null values, false to hide null value paths
     */
    public boolean isShowNullValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true to hide dropwizard configuration bindings, false to show all binding paths
     */
    public boolean isShowCustomConfigOnly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
