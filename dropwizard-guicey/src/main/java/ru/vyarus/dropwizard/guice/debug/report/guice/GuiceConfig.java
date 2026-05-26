package ru.vyarus.dropwizard.guice.debug.report.guice;

import com.google.inject.Module;
import ru.vyarus.dropwizard.guice.module.GuiceBootstrapModule;
import ru.vyarus.dropwizard.guice.module.yaml.bind.ConfigBindingModule;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Configuration for guice bindings report ({@link GuiceBindingsRenderer}).
 *
 * @author Vyacheslav Rusakov
 * @since 13.08.2019
 */
public class GuiceConfig {

    private final List<String> ignorePackages = new ArrayList<>();

    private final List<Class<? extends Module>> ignoreModules = new ArrayList<>();

    /**
     * @param pkgs packages to hide bindings and modules from
     * @return config object for chained calls
     */
    public GuiceConfig hidePackages(final String... pkgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param modules modules to hide
     * @return config object for chained calls
     */
    @SafeVarargs
    public final GuiceConfig hideModules(final Class<? extends Module>... modules) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Hide guice bindings.
     *
     * @return config object for chained calls
     */
    public GuiceConfig hideGuiceBindings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Hide guicey bindings. Includes yaml configuration bindings ({@link #hideYamlBindings()}).
     *
     * @return config object for chained calls
     */
    public GuiceConfig hideGuiceyBindings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Hide yaml configuration bindings.
     *
     * @return config object for chained calls
     */
    public GuiceConfig hideYamlBindings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return list of packages to ignore or empty list
     */
    public List<String> getIgnorePackages() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return list of modules to ignore or empty list
     */
    public List<Class<? extends Module>> getIgnoreModules() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
