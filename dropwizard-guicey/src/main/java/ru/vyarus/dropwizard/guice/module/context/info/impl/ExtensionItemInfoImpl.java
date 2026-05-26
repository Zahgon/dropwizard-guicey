package ru.vyarus.dropwizard.guice.module.context.info.impl;

import com.google.common.base.Preconditions;
import com.google.common.collect.Sets;
import com.google.inject.Binding;
import ru.vyarus.dropwizard.guice.module.context.ConfigItem;
import ru.vyarus.dropwizard.guice.module.context.ConfigScope;
import ru.vyarus.dropwizard.guice.module.context.info.ExtensionItemInfo;
import ru.vyarus.dropwizard.guice.module.context.info.ItemId;
import ru.vyarus.dropwizard.guice.module.installer.FeatureInstaller;
import ru.vyarus.dropwizard.guice.module.installer.install.JerseyInstaller;
import ru.vyarus.dropwizard.guice.module.installer.install.WebInstaller;
import java.util.Set;

/**
 * Extension item info implementation.
 *
 * @author Vyacheslav Rusakov
 * @since 06.07.2016
 */
public class ExtensionItemInfoImpl extends ClassItemInfoImpl implements ExtensionItemInfo {

    private Class<? extends FeatureInstaller> installedBy;

    private boolean lazy;

    private boolean jerseyManaged;

    private Binding manualBinding;

    private final Set<ItemId> disabledBy = Sets.newLinkedHashSet();

    // little hack used to preserve installer reference during initialization
    private FeatureInstaller installer;

    private boolean optional;

    /**
     * Create item.
     *
     * @param type extension type
     */
    public ExtensionItemInfoImpl(final Class<?> type) {
        super(ConfigItem.Extension, type);
        // not initialized while installer not set
        this.complete = false;
    }

    @Override
    public Set<ItemId> getDisabledBy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Class<? extends FeatureInstaller> getInstalledBy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isFromScan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isLazy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isJerseyManaged() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isGuiceBinding() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isOptional() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param lazy lazy extension
     */
    public void setLazy(final boolean lazy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param jerseyManaged jersey managed extension
     */
    public void setJerseyManaged(final boolean jerseyManaged) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param manualBinding manually declared guice binding
     */
    public void setManualBinding(final Binding manualBinding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return manually declared guice binding
     */
    public Binding getManualBinding() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return installer recognized extension
     */
    public FeatureInstaller getInstaller() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param installer installer recognized extension
     */
    public void setInstaller(final FeatureInstaller installer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param optional optional extension
     */
    public void setOptional(final boolean optional) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isWebExtension() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isJerseyExtension() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
