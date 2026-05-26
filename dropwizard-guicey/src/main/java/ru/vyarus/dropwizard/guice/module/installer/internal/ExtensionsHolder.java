package ru.vyarus.dropwizard.guice.module.installer.internal;

import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import ru.vyarus.dropwizard.guice.module.context.info.impl.ExtensionItemInfoImpl;
import ru.vyarus.dropwizard.guice.module.installer.FeatureInstaller;
import ru.vyarus.dropwizard.guice.module.installer.order.OrderComparator;
import ru.vyarus.dropwizard.guice.module.installer.order.Ordered;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Bean used to hold found extensions (after scan with installers) to register them in dropwizard after
 * injector creation.
 * <p>
 * Internal api. Use {@link ru.vyarus.dropwizard.guice.module.GuiceyConfigurationInfo} instead.
 *
 * @author Vyacheslav Rusakov
 * @since 01.09.2014
 */
public class ExtensionsHolder {

    private final List<FeatureInstaller> installers;

    private final List<ScanItem> scanExtensions = new ArrayList<>();

    private List<ExtensionItemInfoImpl> extensionsData;

    private final List<Class<? extends FeatureInstaller>> installerTypes;

    private final Map<Class<? extends FeatureInstaller>, List<Class<?>>> extensions = Maps.newHashMap();

    /**
     * Create extensions holder.
     *
     * @param installers installers
     */
    public ExtensionsHolder(final List<FeatureInstaller> installers) {
        this.installers = installers;
        this.installerTypes = Lists.transform(installers, FeatureInstaller::getClass);
    }

    /**
     * @return extensions recognized by classpath scan
     */
    public List<ScanItem> getScanExtensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Auto scan performed under configuration phase, but actual extensions registration only in run phase
     * because manual extensions could be added at run phase (and manual extensions must be registered in priority).
     *
     * @param candidate potential extension
     * @return true if extension accepted
     */
    public boolean acceptScanCandidate(final Class<?> candidate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Prepare known extensions for installation.
     *
     * @param extensionsData extensions data
     */
    public void registerExtensions(final List<ExtensionItemInfoImpl> extensionsData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return registered extensions objects
     */
    public List<ExtensionItemInfoImpl> getExtensionsData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return list of all registered installer instances
     */
    public List<FeatureInstaller> getInstallers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return list of all registered installer types
     */
    public List<Class<? extends FeatureInstaller>> getInstallerTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param installer installer type
     * @return list of all found extensions for installer or null if nothing found.
     */
    public List<Class<?>> getExtensions(final Class<? extends FeatureInstaller> installer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Order extension according to {@link ru.vyarus.dropwizard.guice.module.installer.order.Order} annotation.
     * Installer must implement {@link ru.vyarus.dropwizard.guice.module.installer.order.Ordered} otherwise
     * no order appear.
     */
    public void order() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extension item, detected with classpath scan.
     */
    public static class ScanItem {

        private final Class<?> type;

        private final FeatureInstaller installer;

        /**
         * Create item.
         *
         * @param type      extension type
         * @param installer recognized installer
         */
        public ScanItem(final Class<?> type, final FeatureInstaller installer) {
            this.type = type;
            this.installer = installer;
        }

        /**
         * @return extension type
         */
        public Class<?> getType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * @return recognized installer
         */
        public FeatureInstaller getInstaller() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
