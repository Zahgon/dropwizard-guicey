package ru.vyarus.dropwizard.guice.module.context.info;

import com.google.common.base.Preconditions;
import java.util.*;

/**
 * As multiple instances of the same type may be used during configuration (e.g. bundle or module) then it's not
 * enough to declare just class in order to identify type.
 * <p>
 * Identity string is generated using object hash code (the same way as used in default {@link Object#toString()}.
 * It is assumed that no one would override bundle hash code (who would be?) and toString so using the same
 * hash as in default toString would be ideal for instance identification (at least instance could be easily
 * associated in debugger).
 * <p>
 * Type has special equals behaviour: id, created from class only is equal to any instance identity (containing
 * instance identifier). This simplifies searches by class only. In order to make this work, hash code for itemId
 * is the same for all ids of the same type.
 * <p>
 * Reminder:
 * <ul>
 * <li>Identity object could always be prepared from instance: {@code ItemId.from(instance)}</li>
 * <li>Class item could be used to detect instanes: e.g. {@code listOfIds.contains(ItemId.from(MyModule.class))}
 * will be true if instance id is contained in collection.</li>
 * </ul>
 *
 * @param <T> class type
 * @author Vyacheslav Rusakov
 * @since 05.07.2019
 */
public final class ItemId<T> {

    private final Class<T> type;

    private final String id;

    @SuppressWarnings("unchecked")
    private ItemId(final Class<?> type, final String identity) {
        this.type = (Class<T>) Preconditions.checkNotNull(type);
        this.id = identity;
    }

    /**
     * @return type
     */
    public Class<T> getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return object instance hash or null
     */
    public String getIdentity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates object instance identity string. Returned code is the same as number part
     * after "@" in default {@link Object#toString()}.
     *
     * @param instance object instance
     * @return identity string (hash)
     */
    public static String identity(final Object instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Construct type key for instance of class. When called with class instance it's equivalent to
     * {@link #from(Class)} call.
     *
     * @param instance instance of object representing type (bundle, modules) or class
     * @param <T>      class type
     * @return type key
     */
    public static <T> ItemId<T> from(final Object instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Construct type key for class only. Useful when only one instance of type class is used.
     *
     * @param type type class
     * @param <T>  class type
     * @return type key
     */
    public static <T> ItemId<T> from(final Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Utility method to project collections of item ids into classes. If list contains multiple instance ids of
     * the same type then resulted list will contain only one type (and so resulted list will be shorter).
     *
     * @param items item ids
     * @param <T>   target items class type (when possible to declare)
     * @return list of classes from provided ids
     */
    public static <T> List<Class<T>> typesOnly(final Collection<ItemId<T>> items) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings({ "checkstyle:NeedBraces", "PMD.ControlStatementBraces" })
    public boolean equals(final Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
