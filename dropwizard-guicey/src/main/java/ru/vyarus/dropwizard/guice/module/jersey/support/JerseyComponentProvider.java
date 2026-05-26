package ru.vyarus.dropwizard.guice.module.jersey.support;

import com.google.inject.Injector;
import org.glassfish.hk2.api.ProxyCtl;
import org.glassfish.jersey.internal.inject.InjectionManager;
import ru.vyarus.dropwizard.guice.debug.util.RenderUtils;
import jakarta.inject.Provider;

/**
 * Lazy "bridge" used to register HK2 types in guice context. Guice context is created before HK2,
 * so such lazy binding is the only way to register types properly.
 * <p>Provider used on stage when HK2 context is not started and guice context is gust starting,
 * so both injectors resolved lazily.</p>
 *
 * @param <T> injection type
 * @see ru.vyarus.dropwizard.guice.injector.lookup.InjectorProvider
 */
public class JerseyComponentProvider<T> implements Provider<T> {

    private final Provider<Injector> injector;

    private final Class<T> type;

    /**
     * Create provider.
     *
     * @param injector injector provider
     * @param type     provided service type
     */
    public JerseyComponentProvider(final Provider<Injector> injector, final Class<T> type) {
        this.injector = injector;
        this.type = type;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
