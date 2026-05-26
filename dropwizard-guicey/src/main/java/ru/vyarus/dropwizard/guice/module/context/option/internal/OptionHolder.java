package ru.vyarus.dropwizard.guice.module.context.option.internal;

import ru.vyarus.dropwizard.guice.module.context.option.Option;

/**
 * Holds used options (set or read) info.
 *
 * @param <T> option value type (actually not used due to enums,
 *            but stayed to indicate option and value type connection)
 * @author Vyacheslav Rusakov
 * @since 09.08.2016
 */
public final class OptionHolder<T> {

    private final Option<T> option;

    private boolean used;

    private boolean set;

    private T value;

    /**
     * Create holder.
     *
     * @param option option
     */
    public OptionHolder(final Option<T> option) {
        this.option = option;
        value = option.getDefaultValue();
    }

    /**
     * @return true if option value was read, false otherwise
     */
    public boolean isUsed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true if custom option value was set, false otherwise
     */
    public boolean isSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return option value (default of set)
     */
    public T getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param value new option value
     */
    public void setValue(final T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
