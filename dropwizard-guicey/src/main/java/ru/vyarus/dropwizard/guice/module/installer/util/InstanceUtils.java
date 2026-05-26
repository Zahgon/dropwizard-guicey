package ru.vyarus.dropwizard.guice.module.installer.util;

import com.google.common.primitives.Primitives;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.stream.Collectors;

/**
 * Class instance creation utility (to gather all instantiations in one place).
 *
 * @author Vyacheslav Rusakov
 * @since 16.11.2023
 */
public final class InstanceUtils {

    private InstanceUtils() {
    }

    /**
     * Create a new instance using a no-args constructor.
     *
     * @param type class
     * @param <T>  instance type
     * @return class instance
     * @see #createWithAnyConstructor(Class) to search for an appropriate constructor and simulate arguments
     */
    public static <T> T create(final Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Shortcut for {@link #create(Class, Class[], Object...)} for one constructor argument.
     *
     * @param type  class
     * @param param constructor parameter type
     * @param arg   parameter value
     * @param <T>   instance type
     * @return object instance
     */
    public static <T> T create(final Class<T> type, final Class<?> param, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a new instance using the constructor with provided parameters and values.
     *
     * @param type  class
     * @param param constructor parameter types
     * @param args  constructor arguments
     * @param <T>   instance type
     * @return object instance
     */
    public static <T> T create(final Class<T> type, final Class<?>[] param, final Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create new instance using constructor with provided params and nulls as values.
     *
     * @param type  class
     * @param param constructor params
     * @param <T>   instance type
     * @return object instance
     */
    public static <T> T createWithNulls(final Class<T> type, final Class<?>... param) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create new instance using constructor with provided params and dummy values (simulated non-null objects
     * to cheat constructor non-null checks or simple argument object method calls).
     *
     * @param type  class
     * @param param constructor params
     * @param <T>   instance type
     * @return object instance
     */
    public static <T> T createWithDummyArgs(final Class<T> type, final Class<?>... param) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a dummy object instance.
     * Supports: primitives, arrays, interfaces, and custom objects.
     * <p>
     * Use in tests or for test-related stuff!
     *
     * @param type type to instantiate
     * @return object instance
     */
    @SuppressWarnings({ "checkstyle:CyclomaticComplexity", "PMD.CyclomaticComplexity" })
    public static Object createDummyInstance(final Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * For tests ONLY!
     * <p>
     * First tries to use a default constructor, then search for a declared constructor with minimal arguments
     * and try to instantiate with ulls. If nulls not work (constructor calls argument methods or performs non-null
     * validations), try to create dummy objects for arguments.
     *
     * @param type class
     * @param <T>  target type
     * @return class instance
     */
    @SuppressWarnings({ "PMD.PreserveStackTrace", "checkstyle:ReturnCount" })
    public static <T> T createWithAnyConstructor(final Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Search for a constructor with minimum arguments.
     * Note: if the class does not have declared constructors - null would be returned!
     *
     * @param source source class
     * @param <T>    class type
     * @return constructor with minimum arguments or null for interface or if no constructors declared
     */
    @SuppressWarnings("unchecked")
    public static <T> Constructor<T> findMinimalConstructor(final Class<T> source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isSimpler(final Constructor<?> source, final Constructor<?> cand) {
        if (source.getParameterCount() == cand.getParameterCount()) {
            // try to compare parameters complexity (constructor with more primitives is simpler)
            return countComplexity(source) > countComplexity(cand);
        }
        return source.getParameterCount() > cand.getParameterCount();
    }

    private static int countComplexity(final Constructor<?> ctor) {
        int complexity = 0;
        // primitive params in priority
        for (Class<?> param : ctor.getParameterTypes()) {
            complexity += Primitives.unwrap(param).isPrimitive() ? 1 : 2;
        }
        return complexity;
    }
}
