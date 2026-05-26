package ru.vyarus.dropwizard.guice.test.track;

import com.codahale.metrics.MetricRegistry;
import com.google.common.base.Stopwatch;
import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;
import ru.vyarus.dropwizard.guice.test.util.PrintUtils;

/**
 * AOP interceptor redirect calls from the real bean into spy object, which was created around the same real bean.
 * <p>
 * There is a chicken-egg problem: service binding can't be overridden (with spy instance), because spy requires
 * service instance for construction. So, instead of replacing bean, we intercept bean calls. Actual spy object
 * is created lazily just after injector creation. On the first call, AOP interceptor breaks the current aop chain
 * (if other interceptors registered) and redirect calls to spy, which again calls the same service (including
 * aop handler), but, this time, it processes normally.
 *
 * @param <T> bean type
 */
public class TrackerProxy<T> implements MethodInterceptor {

    private final Tracker<T> tracker;

    private final int maxToString;

    /**
     * Create proxy.
     *
     * @param type    service type
     * @param config  config
     * @param metrics metrics
     */
    public TrackerProxy(final Class<T> type, final TrackerConfig config, final MetricRegistry metrics) {
        this.maxToString = config.getMaxStringLength();
        this.tracker = new Tracker<>(type, config, metrics);
    }

    /**
     * @return tracker instance
     */
    public Tracker<T> getTracker() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized Object invoke(final MethodInvocation methodInvocation) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
