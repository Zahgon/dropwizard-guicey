package ru.vyarus.dropwizard.guice.module;

import com.google.inject.Injector;
import com.google.inject.Module;
import io.dropwizard.core.Configuration;
import io.dropwizard.core.setup.Environment;
import ru.vyarus.dropwizard.guice.injector.InjectorFactory;
import ru.vyarus.dropwizard.guice.injector.lookup.InjectorLookup;
import ru.vyarus.dropwizard.guice.module.context.ConfigItem;
import ru.vyarus.dropwizard.guice.module.context.ConfigurationContext;
import ru.vyarus.dropwizard.guice.module.context.stat.StatTimer;
import ru.vyarus.dropwizard.guice.module.installer.internal.CommandSupport;
import ru.vyarus.dropwizard.guice.module.installer.internal.ExtensionsHolder;
import ru.vyarus.dropwizard.guice.module.installer.internal.ExtensionsSupport;
import ru.vyarus.dropwizard.guice.module.installer.internal.ModulesSupport;
import ru.vyarus.dropwizard.guice.module.installer.util.BundleSupport;
import ru.vyarus.dropwizard.guice.module.installer.util.FeatureUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import static ru.vyarus.dropwizard.guice.GuiceyOptions.InjectorStage;
import static ru.vyarus.dropwizard.guice.module.context.stat.Stat.BundleTime;
import static ru.vyarus.dropwizard.guice.module.context.stat.Stat.CommandTime;
import static ru.vyarus.dropwizard.guice.module.context.stat.Stat.ExtensionsInstallationTime;
import static ru.vyarus.dropwizard.guice.module.context.stat.Stat.ExtensionsRecognitionTime;
import static ru.vyarus.dropwizard.guice.module.context.stat.Stat.GuiceyBundleRunTime;
import static ru.vyarus.dropwizard.guice.module.context.stat.Stat.GuiceyTime;
import static ru.vyarus.dropwizard.guice.module.context.stat.Stat.InjectorCreationTime;
import static ru.vyarus.dropwizard.guice.module.context.stat.Stat.InstallersTime;
import static ru.vyarus.dropwizard.guice.module.context.stat.Stat.ModulesProcessingTime;
import static ru.vyarus.dropwizard.guice.module.context.stat.Stat.RunTime;

/**
 * Guicey run logic performed under dropwizard run phase.
 *
 * @author Vyacheslav Rusakov
 * @since 05.08.2019
 */
public class GuiceyRunner {

    private final ConfigurationContext context;

    private Injector injector;

    /**
     * Create runner.
     *
     * @param context       configuration context
     * @param configuration configuration
     * @param environment   environment
     */
    public GuiceyRunner(final ConfigurationContext context, final Configuration configuration, final Environment environment) {
        context.stat().timer(GuiceyTime);
        context.stat().timer(RunTime);
        context.runPhaseStarted(configuration, environment);
        this.context = context;
    }

    /**
     * Process run phase for guicey bundles.
     * Note: dropwizard bundles registered after {@link ru.vyarus.dropwizard.guice.GuiceBundle} (or within it) will
     * be processed after that point (because they will be registered after guice bundle and so dropwizard will call
     * their run methods after guice bundle's run).
     *
     * @throws Exception if something goes wrong
     */
    public void runBundles() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extensions could be registered in run phase too. Auto scan was performed under configuration phase, but without
     * registration (only recognition) - now register all extensions.
     */
    public void registerExtensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Prepare guice modules for injector creation.
     */
    public void prepareModules() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If configuration from guice bindings is enabled, configured guice modules will be repackaged in order to
     * resolve all configured bindings (and filter disabled bindings to simulate common extensions disable behaviour).
     * <p>
     * Note that analysis step use guice elements SPI, which guice will use in any case. And to avoid duplicate work
     * on injector creation, analyzed elements are packaged into synthetic guice module and passed to injector
     * instead of original modules.
     * <p>
     * After bindings analysis all extensions are finally registered and entire configuration info is finalized.
     * <p>
     * When bindings configuration is disabled (with
     * {@link ru.vyarus.dropwizard.guice.GuiceyOptions#AnalyzeGuiceModules}), no modules repackaging is applied
     * (exact legacy guicey behavior). It may also be useful to disable feature to check for side effects.
     *
     * @return modules to use
     */
    public Iterable<Module> analyzeAndRepackageBindings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param injectorFactory configured injector factory
     * @param modules         guice modules to use for injector
     */
    public void createInjector(final InjectorFactory injectorFactory, final Iterable<Module> modules) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Execute extensions installation (by type and instance).
     */
    public void installExtensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Inject application fields (to use in run method).
     */
    public void injectApplication() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Inject fields in registered commands. This step is actually required only if currently executed dropwizard
     * command require such injections.
     */
    @SuppressWarnings("unchecked")
    public void injectCommands() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Run lifecycle end.
     */
    public void runFinished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
