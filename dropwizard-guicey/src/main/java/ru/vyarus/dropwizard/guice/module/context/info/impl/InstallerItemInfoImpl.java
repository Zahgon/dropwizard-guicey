package ru.vyarus.dropwizard.guice.module.context.info.impl;

import com.google.common.collect.Sets;
import ru.vyarus.dropwizard.guice.module.context.ConfigItem;
import ru.vyarus.dropwizard.guice.module.context.ConfigScope;
import ru.vyarus.dropwizard.guice.module.context.info.ItemId;
import ru.vyarus.dropwizard.guice.module.context.info.InstallerItemInfo;
import java.util.Set;

/**
 * Installer item info implementation.
 *
 * @author Vyacheslav Rusakov
 * @since 06.07.2016
 */
public class InstallerItemInfoImpl extends ClassItemInfoImpl implements InstallerItemInfo {

    private final Set<ItemId> disabledBy = Sets.newLinkedHashSet();

    /**
     * Create item.
     *
     * @param type installer type
     */
    public InstallerItemInfoImpl(final Class<?> type) {
        super(ConfigItem.Installer, type);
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
    public boolean isFromScan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
