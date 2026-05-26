package ru.vyarus.guicey.jdbi3.module;

import com.google.inject.matcher.Matcher;
import java.lang.reflect.Method;

/**
 * Matcher to filter synthetic methods (to avoid warnings on aop proxies creation).
 *
 * @author Vyacheslav Rusakov
 * @since 17.09.2018
 */
public final class NoSyntheticMatcher implements Matcher<Method> {

    private static final NoSyntheticMatcher NO_SYNTHETIC_MATCHER = new NoSyntheticMatcher();

    private NoSyntheticMatcher() {
    }

    /**
     * @return method matcher for filtering synthetic methods
     */
    public static NoSyntheticMatcher instance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean matches(final Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
