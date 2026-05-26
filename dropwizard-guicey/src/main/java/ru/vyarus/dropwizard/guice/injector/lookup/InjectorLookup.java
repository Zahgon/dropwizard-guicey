package ru.vyarus.dropwizard.guice.injector.lookup;

import com.google.inject.Injector;
import io.dropwizard.core.Application;
import io.dropwizard.core.setup.Environment;
import ru.vyarus.dropwizard.guice.module.context.SharedConfigurationState;
import java.util.Optional;

/**
 * Application injector static lookup utility.
 *
 * @author Vyacheslav Rusakov
 * @since 19.04.2015
 */
@SuppressWarnings("PMD.SingleMethodSingleton")
public final class InjectorLookup {

    private InjectorLookup() {
    }

    /**
     * @param application application instance
     * @return optional with or without application-bound injector
     */
    public static Optional<Injector> getInjector(final Application application) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param environment environment instance
     * @return optional with or without application-bound injector
     */
    public static Optional<Injector> getInjector(final Environment environment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Shortcut to directly obtain bean instance.
     *
     * @param application application instance
     * @param bean        bean type
     * @param <T>         bean type
     * @return bean instance, obtained from guice injector
     */
    public static <T> Optional<T> getInstance(final Application application, final Class<T> bean) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Shortcut to directly obtain bean instance.
     *
     * @param environment environment instance
     * @param bean        bean type
     * @param <T>         bean type
     * @return bean instance, obtained from guice injector
     */
    public static <T> Optional<T> getInstance(final Environment environment, final Class<T> bean) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Used internally to register application specific injector.
     *
     * @param application application instance
     * @param injector    injector instance
     */
    public static void registerInjector(final Application application, final Injector injector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
