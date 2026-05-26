package ru.vyarus.dropwizard.guice.debug.report.diagnostic;

/**
 * Diagnostic reporting configuration. Config instance could be configured in chained fashion:
 * <pre><code>
 *     DiagnosticConfig config = new DiagnosticConfig()
 *          .printBundles()
 *          .printInstallers()
 *          .printExtensions()
 * </code></pre>
 * There are two presets for enabling default info logging (most commonly useful, {{@link #printDefaults()}})
 * and all info logging ({@link #printAll()}):
 * <pre><code>
 *     DiagnosticConfig config = new DiagnosticConfig().printDefaults()
 * </code></pre>
 *
 * @author Vyacheslav Rusakov
 * @see DiagnosticRenderer for usage
 * @since 13.07.2016
 */
public final class DiagnosticConfig {

    private boolean commands;

    private boolean bundles;

    private boolean installers;

    private boolean notUsedInstallers;

    private boolean showInstallerInterfaces;

    private boolean disabled;

    private boolean extensions;

    private boolean modules;

    /**
     * @return true if no prints configured, false otherwise
     */
    @SuppressWarnings("checkstyle:BooleanExpressionComplexity")
    public boolean isEmptyConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true if commands logging enabled
     */
    public boolean isPrintCommands() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true if bundles logging enabled
     */
    public boolean isPrintBundles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true if installers logging enabled
     */
    public boolean isPrintInstallers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true if disabled items logging enabled
     */
    public boolean isPrintDisabledItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true if not used installers (without extensions) logging enabled
     */
    public boolean isPrintNotUsedInstallers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true to show additional installer markers indicating implemented interfaces
     */
    public boolean isPrintInstallerInterfaceMarkers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true if extensions logging enabled
     */
    public boolean isPrintExtensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true if guice modules logging enabled
     */
    public boolean isPrintModules() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enables installed commands (with classpath scan) print.
     *
     * @return config instance for chained calls
     */
    public DiagnosticConfig printCommands() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enables used bundles print.
     *
     * @return config instance for chained calls
     */
    public DiagnosticConfig printBundles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enables installers print. By default prints only installers which install at least one extension.
     * <p>
     * If extensions printing enabled ({@link #printExtensions()}), then extensions will be printed
     * just after installer.
     * <p>
     * Both installers and extensions printed in execution order (sorted).
     * <p>
     * If disabled installers print enabled ({@link #printDisabledItems()}) then they will be printed
     * at the end of installers list.
     * <p>
     * All installers printing may be enabled with not used installers ({@link #printNotUsedInstallers()}).
     *
     * @return config instance for chained calls
     */
    public DiagnosticConfig printInstallers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enables disabled items print. Only printed items affected (e.g. installers when {@link #printInstallers()}
     * enabled).
     *
     * @return config instance for chained calls
     */
    public DiagnosticConfig printDisabledItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enables not used installers print. Requires {@link #printInstallers()} enabled.
     *
     * @return config instance for chained calls
     */
    public DiagnosticConfig printNotUsedInstallers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enables installer markers interfaces indication. Useful to understand what installer will do (e.g. install
     * extension by type or by instance or if it performs custom bindings).
     *
     * @return config instance for chained calls
     */
    public DiagnosticConfig printInstallerInterfaceMarkers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enables extensions print. If installers print enabled ({@link #printInstallers()}) then extensions
     * will be printed relative to used installer, otherwise extensions printed as simple list.
     *
     * @return config instance for chained calls
     */
    public DiagnosticConfig printExtensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enables registered guice modules print (only directly registered modules).
     *
     * @return config instance for chained calls
     */
    public DiagnosticConfig printModules() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Shortcut method to enables all possible prints.
     *
     * @return config instance for chained calls
     */
    public DiagnosticConfig printAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enables default prints (most useful info): commands, bundles, installers, extensions, modules.
     *
     * @return config instance for chained calls
     */
    public DiagnosticConfig printDefaults() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
