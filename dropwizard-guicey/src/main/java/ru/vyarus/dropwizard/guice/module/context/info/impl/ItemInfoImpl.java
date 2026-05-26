package ru.vyarus.dropwizard.guice.module.context.info.impl;

import com.google.common.collect.Sets;
import ru.vyarus.dropwizard.guice.module.context.ConfigItem;
import ru.vyarus.dropwizard.guice.module.context.ConfigScope;
import ru.vyarus.dropwizard.guice.module.context.info.ItemId;
import ru.vyarus.dropwizard.guice.module.context.info.ItemInfo;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * Item info implementation.
 *
 * @author Vyacheslav Rusakov
 * @since 06.07.2016
 */
public class ItemInfoImpl implements ItemInfo {

    /**
     * Indicates complete initialization (useful for extensions - installer might be not set).
     */
    protected boolean complete = true;

    private final ItemId id;

    private final ConfigItem itemType;

    private final Set<ItemId> registeredBy = Sets.newLinkedHashSet();

    private ItemId registrationScope;

    private int registrationAttempts;

    // registrations per scope (actual + ignored)
    private final InstanceCounter counter = new InstanceCounter();

    /**
     * Create item.
     *
     * @param itemType item type
     * @param id       item id
     */
    public ItemInfoImpl(final ConfigItem itemType, final ItemId id) {
        this.itemType = itemType;
        this.id = id;
    }

    @Override
    public ItemId getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConfigItem getItemType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Class<?> getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<ItemId> getRegisteredBy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getRegistrationAttempts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isRegistered() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isRegisteredDirectly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ItemId getRegistrationScope() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConfigScope getRegistrationScopeType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getIgnoresByScope(final ItemId scope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getIgnoresByScope(final Class<?> scope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isAllDataCollected() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Record item registration.
     *
     * @param scope registration scope
     */
    public void countRegistrationAttempt(final ItemId scope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Counts instance appearances by scope.
     */
    private static final class InstanceCounter {

        private final Map<ItemId, Integer> counts = new HashMap<>();

        public int count(final ItemId type) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getCount(final ItemId type) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Set<ItemId> getScopes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
