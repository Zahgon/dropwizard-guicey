package ru.vyarus.dropwizard.guice.debug;

import com.google.inject.Binding;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import org.apache.commons.lang3.time.StopWatch;
import org.eclipse.jetty.util.component.LifeCycle;
import org.glassfish.jersey.server.monitoring.ApplicationEvent;
import org.glassfish.jersey.server.monitoring.ApplicationEventListener;
import org.glassfish.jersey.server.monitoring.RequestEvent;
import org.glassfish.jersey.server.monitoring.RequestEventListener;
import ru.vyarus.dropwizard.guice.debug.util.RenderUtils;
import ru.vyarus.dropwizard.guice.module.installer.util.BindingUtils;
import ru.vyarus.dropwizard.guice.module.lifecycle.UniqueGuiceyLifecycleListener;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.configuration.BundlesFromLookupResolvedEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.configuration.BundlesInitializedEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.configuration.ClasspathExtensionsResolvedEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.configuration.CommandsResolvedEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.configuration.ConfigurationHooksProcessedEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.configuration.DropwizardBundlesInitializedEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.configuration.InstallersResolvedEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.configuration.ManualExtensionsValidatedEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.jersey.JerseyConfigurationEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.jersey.JerseyExtensionsInstalledEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.run.ApplicationRunEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.run.BundlesStartedEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.run.ExtensionsInstalledEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.run.ExtensionsResolvedEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.run.InjectorCreationEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.run.ModulesAnalyzedEvent;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Debug guicey lifecycle listener. Could be installed with bundle shortcut:
 * {@link ru.vyarus.dropwizard.guice.GuiceBundle.Builder#printLifecyclePhases()}.
 * <p>
 * Use system out instead of logger because logger in not initialized in time of first events and for
 * more clarity.
 * <p>
 * Split logs with current phase name and startup timer. This should clarify custom logic execution times.
 * <p>
 * If multiple listeners registered, only first registered will be actually used (allow safe multiple registrations).
 *
 * @author Vyacheslav Rusakov
 * @since 17.04.2018
 */
@SuppressWarnings({ "checkstyle:ClassFanOutComplexity", "PMD.ExcessiveImports", "PMD.CouplingBetweenObjects" })
public class LifecycleDiagnostic extends UniqueGuiceyLifecycleListener {

    private static final String BUNDLES = "bundles";

    private static final String DISABLED = "disabled";

    private static final String IGNORED_DUPLICATES = "ignored duplicate instances";

    private static final String NL = "\n";

    private static final String EXTENSIONS = "extensions";

    private static final String INSTALLED_EXTENSIONS = "installed extensions";

    private final boolean showDetails;

    // counting time from listener creation (~same as bundle registration and app initial configuration)
    private final StopWatch timer = StopWatch.createStarted();

    /**
     * Create lifecycle diagnostic.
     *
     * @param showDetails true to show all details (verbose)
     */
    public LifecycleDiagnostic(final boolean showDetails) {
        this.showDetails = showDetails;
    }

    @Override
    protected void configurationHooksProcessed(final ConfigurationHooksProcessedEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void dropwizardBundlesInitialized(final DropwizardBundlesInitializedEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void lookupBundlesResolved(final BundlesFromLookupResolvedEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void bundlesInitialized(final BundlesInitializedEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void commandsResolved(final CommandsResolvedEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void installersResolved(final InstallersResolvedEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void classpathExtensionsResolved(final ClasspathExtensionsResolvedEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void bundlesStarted(final BundlesStartedEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void manualExtensionsValidated(final ManualExtensionsValidatedEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void modulesAnalyzed(final ModulesAnalyzedEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void extensionsResolved(final ExtensionsResolvedEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void injectorCreation(final InjectorCreationEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void extensionsInstalled(final ExtensionsInstalledEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void applicationRun(final ApplicationRunEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void jerseyConfiguration(final JerseyConfigurationEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void jerseyExtensionsInstalled(final JerseyExtensionsInstalledEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("PMD.SystemPrintln")
    private void log(final String message, final Object... args) {
        final int gap = 70;
        final String time = timer.toString();
        final String msg = String.format(message, args);
        final String topLine = String.format("%" + (gap + 3) + "s", "") + String.join("", Collections.nCopies(msg.length(), "\u2500"));
        final String prefix = "__[ " + time + " ]" + String.join("", Collections.nCopies((gap - 6) - time.length(), "_"));
        System.out.println("\n\n" + topLine + NL + prefix + "/  " + msg + "  \\____\n");
    }

    private String fmtDisabled(final List items) {
        return items.isEmpty() ? "" : " (-" + items.size() + ")";
    }

    @SuppressWarnings("PMD.SystemPrintln")
    private void logDetails(final String message, final Collection<?> items) {
        if (items.isEmpty()) {
            return;
        }
        final StringBuilder builder = new StringBuilder().append('\t').append(message).append(" = \n");
        for (Object item : items) {
            builder.append("\t\t").append(item instanceof String ? item : // it is the only way to show something meaningful for proxy
            (item instanceof Proxy ? item.toString() : RenderUtils.renderClassLine(item instanceof Class ? (Class) item : item.getClass()))).append(NL);
        }
        System.out.println(builder.toString());
    }

    /**
     * Jetty listener.
     */
    private final class JettyLifecycleListener implements LifeCycle.Listener {

        @Override
        public void lifeCycleStarting(final LifeCycle event) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void lifeCycleStarted(final LifeCycle event) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void lifeCycleStopping(final LifeCycle event) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void lifeCycleStopped(final LifeCycle event) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Jersey listener.
     */
    private final class JerseyEventListener implements ApplicationEventListener {

        @Override
        @SuppressWarnings({ "checkstyle:MissingSwitchDefault", "PMD.NonExhaustiveSwitch" })
        @SuppressFBWarnings("SF_SWITCH_NO_DEFAULT")
        public void onEvent(final ApplicationEvent event) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public RequestEventListener onRequest(final RequestEvent requestEvent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
