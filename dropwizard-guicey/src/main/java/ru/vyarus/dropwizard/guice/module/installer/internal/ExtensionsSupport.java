package ru.vyarus.dropwizard.guice.module.installer.internal;

import com.google.common.base.Preconditions;
import com.google.inject.Binding;
import com.google.inject.Injector;
import com.google.inject.Module;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.vyarus.dropwizard.guice.module.context.ConfigurationContext;
import ru.vyarus.dropwizard.guice.module.context.OptionalExtensionDisablerScope;
import ru.vyarus.dropwizard.guice.module.context.info.ItemId;
import ru.vyarus.dropwizard.guice.module.context.info.impl.ExtensionItemInfoImpl;
import ru.vyarus.dropwizard.guice.module.installer.FeatureInstaller;
import ru.vyarus.dropwizard.guice.module.installer.feature.jersey.JerseyManaged;
import ru.vyarus.dropwizard.guice.module.installer.install.InstanceInstaller;
import ru.vyarus.dropwizard.guice.module.installer.install.JerseyInstaller;
import ru.vyarus.dropwizard.guice.module.installer.install.TypeInstaller;
import ru.vyarus.dropwizard.guice.module.installer.install.binding.LazyBinding;
import ru.vyarus.dropwizard.guice.module.installer.scanner.InvisibleForScanner;
import ru.vyarus.dropwizard.guice.module.installer.util.FeatureUtils;
import ru.vyarus.dropwizard.guice.module.installer.util.JerseyBinding;
import java.util.ArrayList;
import java.util.List;
import static ru.vyarus.dropwizard.guice.module.installer.InstallersOptions.JerseyExtensionsManagedByGuice;

/**
 * Extensions installation utility.
 *
 * @author Vyacheslav Rusakov
 * @since 01.09.2014
 */
public final class ExtensionsSupport {

    private static final Logger LOGGER = LoggerFactory.getLogger(ExtensionsSupport.class);

    private ExtensionsSupport() {
    }

    /**
     * Register extension (manual or from classpath scan).
     *
     * @param context  configuration context
     * @param type     extension class
     * @param fromScan true for classpath scan
     * @return true if extension recognized by installers, false otherwise
     */
    public static boolean registerExtension(final ConfigurationContext context, final Class<?> type, final boolean fromScan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Register extension.
     *
     * @param context   configuration context
     * @param type      extension type
     * @param installer installer recognized extension (could be null)
     * @param fromScan  from classpath scan
     * @return true if extension recognized
     */
    public static boolean registerExtension(final ConfigurationContext context, final Class<?> type, final FeatureInstaller installer, final boolean fromScan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Register extension from guice binding. Extensions annotated with {@link InvisibleForScanner} are ignored.
     *
     * @param context              configuration context
     * @param type                 extension type
     * @param manualBinding        guice binding from module
     * @param topDeclarationModule top declaration module (which was manually added by user)
     * @return true if extension recognized by installers, false otherwise
     */
    public static boolean registerExtensionBinding(final ConfigurationContext context, final Class<?> type, final Binding<?> manualBinding, final Class<? extends Module> topDeclarationModule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Installs extensions by instance and type. Note that jersey extensions will be processed later after jersey
     * startup.
     *
     * @param context  configuration context
     * @param injector guice injector
     */
    @SuppressWarnings("unchecked")
    public static void installExtensions(final ConfigurationContext context, final Injector injector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Search for matching installer. Extension may match multiple installer, but only one will be actually
     * used (note that installers are ordered).
     *
     * @param type       extension type
     * @param installers installers
     * @return matching installer or null if no matching installer found
     */
    public static FeatureInstaller findInstaller(final Class<?> type, final List<FeatureInstaller> installers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
