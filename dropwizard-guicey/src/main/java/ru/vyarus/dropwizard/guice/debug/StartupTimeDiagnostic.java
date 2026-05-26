package ru.vyarus.dropwizard.guice.debug;

import com.google.common.base.Stopwatch;
import org.eclipse.jetty.util.component.LifeCycle;
import org.glassfish.jersey.server.monitoring.ApplicationEvent;
import org.glassfish.jersey.server.monitoring.ApplicationEventListener;
import org.glassfish.jersey.server.monitoring.RequestEvent;
import org.glassfish.jersey.server.monitoring.RequestEventListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.vyarus.dropwizard.guice.debug.report.start.DropwizardBundlesTracker;
import ru.vyarus.dropwizard.guice.debug.report.start.ManagedTracker;
import ru.vyarus.dropwizard.guice.debug.report.start.ShutdownTimeInfo;
import ru.vyarus.dropwizard.guice.debug.report.start.ShutdownTimeRenderer;
import ru.vyarus.dropwizard.guice.debug.report.start.StartupTimeInfo;
import ru.vyarus.dropwizard.guice.debug.report.start.StartupTimeRenderer;
import ru.vyarus.dropwizard.guice.module.GuiceyConfigurationInfo;
import ru.vyarus.dropwizard.guice.module.context.ConfigItem;
import ru.vyarus.dropwizard.guice.module.context.info.ItemId;
import ru.vyarus.dropwizard.guice.module.context.stat.DetailStat;
import ru.vyarus.dropwizard.guice.module.context.stat.Stat;
import ru.vyarus.dropwizard.guice.module.context.stat.StatsInfo;
import ru.vyarus.dropwizard.guice.module.installer.bundle.GuiceyBundle;
import ru.vyarus.dropwizard.guice.module.lifecycle.UniqueGuiceyLifecycleListener;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.configuration.BeforeInitEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.configuration.BundlesInitializedEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.run.ApplicationRunEvent;
import ru.vyarus.dropwizard.guice.module.lifecycle.event.run.BeforeRunEvent;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Startup time report. Timers could count only time AFTER guice bundle creation (with guice bundle itself).
 * <p>
 * Report hacks dropwizard bundles and managed objects to track all bundles time. Note that it is impossible to
 * track init time of bundles registered before guice bundle.
 * <p>
 * Entire application startup time (measured since guice bundle creation) is split into 3 chunks:
 * <ul>
 * <li> init phase - all dropwizard bundle init methods called
 * <li> run phase - all dropwizard bundles run methods called (+ time of Configuration and Environment creation);
 * also includes application init method
 * <li> web phase - everything after last dropwizard bundle run (including application run method)
 * </ul>
 * <p>
 * To avoid confusion with server startup time - jvm start time is also shown (time from jvm start and before
 * guice bundle creation).
 *
 * @author Vyacheslav Rusakov
 * @since 07.03.2025
 */
@SuppressWarnings({ "ClassDataAbstractionCoupling", "ClassFanOutComplexity", "PMD.ExcessiveImports" })
public class StartupTimeDiagnostic extends UniqueGuiceyLifecycleListener {

    private final Logger logger = LoggerFactory.getLogger(StartupTimeDiagnostic.class);

    private final StartupTimeInfo start = new StartupTimeInfo();

    private final ShutdownTimeInfo stop = new ShutdownTimeInfo();

    // for tracking dw phases in bundles tracker
    @SuppressWarnings("PMD.LooseCoupling")
    private DropwizardBundlesTracker bundlesTracker;

    @Override
    protected void beforeInit(final BeforeInitEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void bundlesInitialized(final BundlesInitializedEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // just before guicey run
    @Override
    protected void beforeRun(final BeforeRunEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // guicey run done
    @Override
    @SuppressWarnings("AnonInnerLength")
    protected void applicationRun(final ApplicationRunEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private class JettyListener implements LifeCycle.Listener {

        private final Stopwatch startTime;

        private final Stopwatch stopTime;

        private final List<Class<?>> startupEvents;

        private Duration startListenersTime;

        private final StatsInfo stats;

        JettyListener(final ApplicationRunEvent event) {
            startTime = Stopwatch.createUnstarted();
            stopTime = Stopwatch.createUnstarted();
            startupEvents = new ArrayList<>();
            stats = event.getInjector().getInstance(GuiceyConfigurationInfo.class).getStats();
        }

        @Override
        public void lifeCycleStarting(final LifeCycle event) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void lifeCycleStarted(final LifeCycle evt) {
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
}
