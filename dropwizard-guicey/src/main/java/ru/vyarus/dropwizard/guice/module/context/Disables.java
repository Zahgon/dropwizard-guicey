package ru.vyarus.dropwizard.guice.module.context;

import ru.vyarus.dropwizard.guice.module.context.info.DropwizardBundleItemInfo;
import ru.vyarus.dropwizard.guice.module.context.info.ExtensionItemInfo;
import ru.vyarus.dropwizard.guice.module.context.info.GuiceyBundleItemInfo;
import ru.vyarus.dropwizard.guice.module.context.info.InstallerItemInfo;
import ru.vyarus.dropwizard.guice.module.context.info.ItemId;
import ru.vyarus.dropwizard.guice.module.context.info.ItemInfo;
import ru.vyarus.dropwizard.guice.module.context.info.ModuleItemInfo;
import ru.vyarus.dropwizard.guice.module.installer.FeatureInstaller;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

/**
 * Common predicates used for items disabling. Use
 * {@link Predicate#and(Predicate)}, {@link Predicate#or(Predicate)} and {@link Predicate#negate()}
 * to build more complex predicates.
 *
 * @author Vyacheslav Rusakov
 * @since 09.04.2018
 */
public final class Disables {

    private Disables() {
    }

    /**
     * Shortcut for {@link #registeredBy(Class[])} for for special scopes (like classpath scan, bundles lookup etc).
     *
     * @param types special scopes
     * @return items registered in specific contexts predicate
     */
    public static Predicate<ItemInfo> registeredBy(final ConfigScope... types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check registration source.  Context class could be
     * {@link io.dropwizard.core.Application},
     * {@link ru.vyarus.dropwizard.guice.module.installer.scanner.ClasspathScanner},
     * {@link ru.vyarus.dropwizard.guice.bundle.GuiceyBundleLookup} and classes implementing
     * {@link ru.vyarus.dropwizard.guice.module.installer.bundle.GuiceyBundle}.
     *
     * @param types context class types
     * @return items registered in specific contexts predicate
     * @see ConfigScope for the list of all special scopes
     */
    public static Predicate<ItemInfo> registeredBy(final Class<?>... types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param scopes registration scope
     * @return predicate for items registered in scope
     */
    public static Predicate<ItemInfo> registeredBy(final ItemId... scopes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Generic item type predicate. It could be installer, bundle, extension or module.
     *
     * @param types configuration types to match
     * @param <T>   expected info container type (if used within single configuration type)
     * @return items of specific type predicate
     */
    public static <T extends ItemInfo> Predicate<T> itemType(final ConfigItem... types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return extension item predicate
     */
    public static Predicate<ExtensionItemInfo> extension() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param installers installers
     * @return predicate for extensions installed by provided installer
     */
    @SafeVarargs
    public static Predicate<ExtensionItemInfo> installedBy(final Class<? extends FeatureInstaller>... installers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Note that only directly registered modules are covered.
     *
     * @return guice module item predicate
     */
    public static Predicate<ModuleItemInfo> module() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return guicey bundle item predicate
     */
    public static Predicate<GuiceyBundleItemInfo> bundle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Note that only directly registered dropwizard bundles are covered.
     *
     * @return guicey dropwizard bundle item predicate
     */
    public static Predicate<DropwizardBundleItemInfo> dropwizardBundle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return installer item predicate
     */
    public static Predicate<InstallerItemInfo> installer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param types target configuration item classes
     * @return exact configuration item types predicate
     */
    public static Predicate<ItemInfo> type(final Class<?>... types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Match packages as "starts with": match all classes in package and subpackages.
     *
     * @param pkgs packages to match (at least one)
     * @return item type package matching predicate
     */
    public static Predicate<ItemInfo> inPackage(final String... pkgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Web extensions are all extensions activated with jetty (including jersey extensions like rest resources).
     * (web extensions identified by installers, implementing
     * {@link ru.vyarus.dropwizard.guice.module.installer.install.WebInstaller})
     *
     * @return web extensions predicate
     */
    public static Predicate<ExtensionItemInfo> webExtension() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Jersey extensions are extensions installed with
     * {@link ru.vyarus.dropwizard.guice.module.installer.install.JerseyInstaller}.
     *
     * @return jersey extensions predicate
     */
    public static Predicate<ExtensionItemInfo> jerseyExtension() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
