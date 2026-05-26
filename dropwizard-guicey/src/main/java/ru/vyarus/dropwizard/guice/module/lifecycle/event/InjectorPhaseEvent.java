package ru.vyarus.dropwizard.guice.module.lifecycle.event;

import com.google.inject.Injector;
import ru.vyarus.dropwizard.guice.debug.report.diagnostic.DiagnosticConfig;
import ru.vyarus.dropwizard.guice.debug.report.diagnostic.DiagnosticRenderer;
import ru.vyarus.dropwizard.guice.debug.report.guice.GuiceAopConfig;
import ru.vyarus.dropwizard.guice.debug.report.guice.GuiceAopMapRenderer;
import ru.vyarus.dropwizard.guice.debug.report.guice.GuiceBindingsRenderer;
import ru.vyarus.dropwizard.guice.debug.report.guice.GuiceConfig;
import ru.vyarus.dropwizard.guice.debug.report.option.OptionsConfig;
import ru.vyarus.dropwizard.guice.debug.report.option.OptionsRenderer;
import ru.vyarus.dropwizard.guice.debug.report.stat.StatsRenderer;
import ru.vyarus.dropwizard.guice.debug.report.tree.ContextTreeConfig;
import ru.vyarus.dropwizard.guice.debug.report.tree.ContextTreeRenderer;
import ru.vyarus.dropwizard.guice.debug.report.web.MappingsConfig;
import ru.vyarus.dropwizard.guice.debug.report.web.WebMappingsRenderer;
import ru.vyarus.dropwizard.guice.module.GuiceyConfigurationInfo;
import ru.vyarus.dropwizard.guice.module.lifecycle.GuiceyLifecycle;
import ru.vyarus.dropwizard.guice.module.lifecycle.internal.EventsContext;

/**
 * Base class from events, started after guice injector creation. Since that moment, finalized guicey configuration
 * could be queued and diagnostic reporters could be used.
 *
 * @author Vyacheslav Rusakov
 * @since 19.04.2018
 */
public abstract class InjectorPhaseEvent extends RunPhaseEvent {

    private final Injector injector;

    private final ReportRenderer reportRenderer = new ReportRenderer();

    /**
     * Create event.
     *
     * @param type    event type
     * @param context event context
     */
    public InjectorPhaseEvent(final GuiceyLifecycle type, final EventsContext context) {
        super(type, context);
        this.injector = context.getInjector();
    }

    /**
     * @return guice injector instance
     */
    public Injector getInjector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return guicey configuration information
     */
    public GuiceyConfigurationInfo getConfigurationInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Renderers provide various views for guicey configuration, which may be used for specific logging.
     *
     * @return access to diagnostic reports renderers
     * @see #renderConfigurationBindings(ru.vyarus.dropwizard.guice.debug.report.yaml.BindingsConfig) for
     * configuration bindings report
     */
    public ReportRenderer getReportRenderer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Guicey configuration reporting rendederers.
     * Does not include configuration bindings report because it's available long before these reports
     * (before guicey configuration process).
     */
    public class ReportRenderer {

        /**
         * Summary report render extensions by type. Useful for configuration overview.
         *
         * @param config config object
         * @return rendered report as string
         */
        public String renderConfigurationSummary(final DiagnosticConfig config) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Tree report render extensions by configuration source. Useful for configuration sources understanding.
         *
         * @param config config object
         * @return rendered report as string
         */
        public String renderConfigurationTree(final ContextTreeConfig config) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Options report.
         *
         * @param config config object
         * @return rendered report as string
         */
        public String renderOptions(final OptionsConfig config) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Guicey timings report.
         *
         * @param hideTiny true to hide timers less then 1ms
         * @return rendered report as string
         */
        public String renderStats(final boolean hideTiny) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Render guice bindings report.
         *
         * @param config config object
         * @return rendered report as string
         */
        public String renderGuiceBindings(final GuiceConfig config) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Render guice aop map report.
         *
         * @param config config object
         * @return rendered report as string
         */
        public String renderGuiceAop(final GuiceAopConfig config) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Render servlet and filter mappings report (including guice servlets and filters).
         *
         * @param config config object
         * @return rendered report as string
         */
        public String renderWebMappings(final MappingsConfig config) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
