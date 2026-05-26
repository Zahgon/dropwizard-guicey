package ru.vyarus.dropwizard.guice.module.lifecycle.internal;

import com.google.common.base.Stopwatch;
import com.google.inject.Binding;
import com.google.inject.Injector;
import com.google.inject.Module;
import io.dropwizard.core.Configuration;
import io.dropwizard.core.ConfiguredBundle;
import io.dropwizard.core.cli.Command;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;
import org.eclipse.jetty.util.component.LifeCycle;
import org.glassfish.jersey.internal.inject.InjectionManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.vyarus.dropwizard.guice.hook.GuiceyConfigurationHook;
import ru.vyarus.dropwizard.guice.module.context.SharedConfigurationState;
import ru.vyarus.dropwizard.guice.module.context.option.Options;
import ru.vyarus.dropwizard.guice.module.context.stat.DetailStat;
import ru.vyarus.dropwizard.guice.module.context.stat.Stat;
import ru.vyarus.dropwizard.guice.module.context.stat.StatTimer;
import ru.vyarus.dropwizard.guice.module.context.stat.StatsTracker;
import ru.vyarus.dropwizard.guice.module.installer.FeatureInstaller;
import ru.vyarus.dropwizard.guice.module.installer.bundle.GuiceyBundle;
import ru.vyarus.dropwizard.guice.module.lifecycle.GuiceyLifecycle;
import ru.vyarus.dropwizard.guice.module.lifecycle.GuiceyLifecycleListener;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.GuiceyLifecycleEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.configuration.BeforeInitEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.configuration.BundlesFromLookupResolvedEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.configuration.BundlesInitializedEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.configuration.BundlesResolvedEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.configuration.ClasspathExtensionsResolvedEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.configuration.CommandsResolvedEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.configuration.ConfigurationHooksProcessedEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.configuration.DropwizardBundlesInitializedEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.configuration.InitializedEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.configuration.InstallersResolvedEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.configuration.ManualExtensionsValidatedEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.jersey.ApplicationShutdownEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.jersey.ApplicationStartedEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.jersey.ApplicationStartingEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.jersey.ApplicationStoppedEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.jersey.JerseyConfigurationEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.jersey.JerseyExtensionsInstalledByEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.jersey.JerseyExtensionsInstalledEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.run.ApplicationRunEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.run.BeforeRunEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.run.BundlesStartedEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.run.ExtensionsInstalledByEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.run.ExtensionsInstalledEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.run.ExtensionsResolvedEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.run.InjectorCreationEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.run.ModulesAnalyzedEvent;
import ru.vyarus.dropwizard.guice.module.yaml.ConfigurationTree;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Lifecycle broadcast internal support.
 *
 * @author Vyacheslav Rusakov
 * @since 17.04.2018
 */
@SuppressWarnings({ "checkstyle:ClassDataAbstractionCoupling", "checkstyle:ClassFanOutComplexity", "PMD.ExcessiveImports", "PMD.TooManyMethods", "PMD.CouplingBetweenObjects" })
public final class LifecycleSupport {

    private final Logger logger = LoggerFactory.getLogger(LifecycleSupport.class);

    private final StatsTracker tracker;

    private final EventsContext context;

    private final Runnable startupHook;

    private GuiceyLifecycle currentStage;

    private final Set<GuiceyLifecycleListener> listeners = new LinkedHashSet<>();

    /**
     * Create support.
     *
     * @param tracker     stats tracker
     * @param options     options
     * @param sharedState shared state
     * @param startupHook startup hook
     */
    public LifecycleSupport(final StatsTracker tracker, final Options options, final SharedConfigurationState sharedState, final Runnable startupHook) {
        this.tracker = tracker;
        this.context = new EventsContext(tracker, options, sharedState);
        this.startupHook = startupHook;
    }

    /**
     * Listener registration.
     *
     * @param listeners lifecycle listener
     */
    public void register(final GuiceyLifecycleListener... listeners) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Hooks processed.
     *
     * @param hooks processed hooks
     */
    public void configurationHooksProcessed(final Set<GuiceyConfigurationHook> hooks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Before gucie bundle initialization.
     *
     * @param bootstrap bootstrap
     */
    public void beforeInit(final Bootstrap bootstrap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Dropwizard bundles initialized.
     *
     * @param bundles  actual bundles
     * @param disabled disabled bundles
     * @param ignored  ignored bundles (duplicates)
     */
    public void dropwizardBundlesInitialized(final List<ConfiguredBundle> bundles, final List<ConfiguredBundle> disabled, final List<ConfiguredBundle> ignored) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Bundles from lookup resolved.
     *
     * @param bundles resolved bundles
     */
    public void bundlesFromLookupResolved(final List<GuiceyBundle> bundles) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * All bundles resolved.
     *
     * @param bundles  actual bundles
     * @param disabled disabled bundles
     * @param ignored  ignored bundles (duplicates)
     */
    public void bundlesResolved(final List<GuiceyBundle> bundles, final List<GuiceyBundle> disabled, final List<GuiceyBundle> ignored) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Guicey bundles initialized.
     *
     * @param bundles  actual bundles
     * @param disabled disabled bundles
     * @param ignored  ignored bundles (duplicates)
     */
    public void bundlesInitialized(final List<GuiceyBundle> bundles, final List<GuiceyBundle> disabled, final List<GuiceyBundle> ignored) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Commands resolved.
     *
     * @param installed registered commands
     */
    public void commandsResolved(final List<Command> installed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Installers resolved.
     *
     * @param installers actual installers
     * @param disabled   disabled installers
     */
    public void installersResolved(final List<FeatureInstaller> installers, final List<Class<? extends FeatureInstaller>> disabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Classpath scan done.
     *
     * @param extensions extensions detected
     */
    public void classpathExtensionsResolved(final List<Class<?>> extensions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Guice bundle initialization done.
     */
    public void initialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Guice bundle run.
     *
     * @param configuration     configuration
     * @param configurationTree parsed configuration
     * @param environment       environment
     */
    @SuppressWarnings("checkstyle:AnonInnerLength")
    public void runPhase(final Configuration configuration, final ConfigurationTree configurationTree, final Environment environment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Guicey bundles run done.
     *
     * @param bundles started bundles
     */
    public void bundlesStarted(final List<GuiceyBundle> bundles) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Manual extensions validated.
     *
     * @param extensions all extensions
     * @param validated  manual extensions
     */
    public void manualExtensionsValidated(final List<Class<?>> extensions, final List<Class<?>> validated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Guice modules analyzed.
     *
     * @param modules                  modules
     * @param extensions               resolved extensions
     * @param transitiveModulesRemoved removed modules
     * @param bindingsRemoved          removed bindings
     */
    public void modulesAnalyzed(final List<Module> modules, final List<Class<?>> extensions, final List<Class<? extends Module>> transitiveModulesRemoved, final List<Binding> bindingsRemoved) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extensions resolved.
     *
     * @param extensions actual extensions
     * @param disabled   disabled extensions
     */
    public void extensionsResolved(final List<Class<?>> extensions, final List<Class<?>> disabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Before injector creation.
     *
     * @param modules    guice modules
     * @param overriding overriding modules
     * @param disabled   disabled modules
     * @param ignored    ignored modules (duplicate)
     */
    public void injectorCreation(final List<Module> modules, final List<Module> overriding, final List<Module> disabled, final List<Module> ignored) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Injector available.
     *
     * @param injector injector
     */
    public void injectorPhase(final Injector injector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extensions installed.
     *
     * @param installer installer type
     * @param installed extensions
     */
    public void extensionsInstalled(final Class<? extends FeatureInstaller> installer, final List<Class<?>> installed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * All extensions installed.
     *
     * @param extensions installed extensions
     */
    public void extensionsInstalled(final List<Class<?>> extensions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Guice bundle started. Application run is up ahead.
     */
    public void applicationRun() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Application starting (application run method is called but neither managed nor jersey context not started).
     */
    private void applicationStarting() {
        broadcast(new ApplicationStartingEvent(context));
    }

    /**
     * Jersey configuration started.
     *
     * @param injectionManager injection manager
     */
    public void jerseyConfiguration(final InjectionManager injectionManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Jersey extensions installed.
     *
     * @param installer installer type
     * @param installed installed extensions
     */
    public void jerseyExtensionsInstalled(final Class<? extends FeatureInstaller> installer, final List<Class<?>> installed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * All jersey extensions installed.
     *
     * @param extensions installed extensions
     */
    public void jerseyExtensionsInstalled(final List<Class<?>> extensions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return current lifecycle phase
     */
    public GuiceyLifecycle getStage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void broadcast(final GuiceyLifecycleEvent event) {
        if (!listeners.isEmpty()) {
            final StatTimer timer = tracker.timer(Stat.ListenersTime);
            final Stopwatch eventTimer = tracker.detailTimer(DetailStat.Listener, event.getClass());
            listeners.forEach(l -> l.onEvent(event));
            eventTimer.stop();
            timer.stop();
        }
        currentStage = event.getType();
    }

    private void applicationStarted() {
        broadcast(new ApplicationStartedEvent(context));
        startupHook.run();
    }

    private void applicationShutdown() {
        broadcast(new ApplicationShutdownEvent(context));
    }

    private void applicationStopped() {
        broadcast(new ApplicationStoppedEvent(context));
    }
}
