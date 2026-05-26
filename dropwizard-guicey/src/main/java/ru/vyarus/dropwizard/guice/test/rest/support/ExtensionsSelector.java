package ru.vyarus.dropwizard.guice.test.rest.support;

import ru.vyarus.dropwizard.guice.module.GuiceyConfigurationInfo;
import ru.vyarus.dropwizard.guice.module.context.Filters;
import ru.vyarus.dropwizard.guice.module.context.info.ItemId;
import ru.vyarus.dropwizard.guice.module.installer.feature.jersey.ResourceInstaller;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Helper class to implement extension selector from guicey info.
 *
 * @author Vyacheslav Rusakov
 * @since 25.02.2025
 */
public class ExtensionsSelector {

    private final GuiceyConfigurationInfo info;

    /**
     * Create selector.
     *
     * @param info guicey info
     */
    public ExtensionsSelector(final GuiceyConfigurationInfo info) {
        this.info = info;
    }

    /**
     * @return list of enabled rest resources
     */
    public List<Class<?>> getResources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return count of disabled rest resources
     */
    public int getDisabledResourcesCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return list of enabled jersey extensions
     */
    public List<Class<?>> getExtensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return count of disabled jersey extensions
     */
    public int getDisabledExtensionsCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
