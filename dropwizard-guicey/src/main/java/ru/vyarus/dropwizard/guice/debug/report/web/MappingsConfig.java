package ru.vyarus.dropwizard.guice.debug.report.web;

/**
 * Web mappings report configuration ({@link WebMappingsRenderer}). By default config will show nothing and
 * user must enable main or admin context (or both). In enabled context only user servlets and filters will be shown,
 * so if you want to see dropwizard bindings - they must be explicitly activated. Guice servlets and filters
 * are also not visible by default.
 *
 * @author Vyacheslav Rusakov
 * @since 24.10.2019
 */
public class MappingsConfig {

    private boolean guiceMappings;

    private boolean dropwizardMappings;

    private boolean mainContext;

    private boolean adminContext;

    /**
     * Show main context mappings.
     *
     * @return config instance for chained calls
     */
    public MappingsConfig showMainContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Show admin context mappings.
     *
     * @return config instance for chained calls
     */
    public MappingsConfig showAdminContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Show guice {@link com.google.inject.servlet.ServletModule} mappings and
     * {@link com.google.inject.servlet.GuiceFilter} registrations.
     *
     * @return config instance for chained calls
     */
    public MappingsConfig showGuiceMappings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Show default servlets and filters configured by dropwizard (including jersey servlet).
     *
     * @return config instance for chained calls
     */
    public MappingsConfig showDropwizardMappings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true to show guice filters and servlets together with {@link com.google.inject.servlet.GuiceFilter}
     */
    public boolean isGuiceMappings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true to show default servlets and filters
     */
    public boolean isDropwizardMappings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true to show main context mappings
     */
    public boolean isMainContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true to show admin context mappings
     */
    public boolean isAdminContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
