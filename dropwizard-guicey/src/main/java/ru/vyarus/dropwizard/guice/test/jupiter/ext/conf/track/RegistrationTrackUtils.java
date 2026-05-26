package ru.vyarus.dropwizard.guice.test.jupiter.ext.conf.track;

import com.google.common.collect.ImmutableList;
import ru.vyarus.dropwizard.guice.debug.util.RenderUtils;
import ru.vyarus.dropwizard.guice.module.installer.util.StackUtils;
import ru.vyarus.dropwizard.guice.test.jupiter.env.field.AnnotatedField;
import ru.vyarus.dropwizard.guice.test.jupiter.ext.TestDropwizardAppExtension;
import ru.vyarus.dropwizard.guice.test.jupiter.ext.TestGuiceyAppExtension;
import ru.vyarus.dropwizard.guice.test.jupiter.ext.conf.ExtensionBuilder;
import ru.vyarus.dropwizard.guice.test.jupiter.ext.conf.ExtensionConfig;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

/**
 * Utilities for rendering registration tracking info for hooks and setup test objects.
 *
 * @author Vyacheslav Rusakov
 * @since 20.05.2022
 */
@SuppressWarnings("PMD.UseVarargs")
public final class RegistrationTrackUtils {

    private static final List<Class<?>> EXT_INFRA = ImmutableList.of(ExtensionBuilder.class, TestExtensionsTracker.class, ExtensionConfig.class, RegistrationTrackUtils.class, TestGuiceyAppExtension.class, TestDropwizardAppExtension.class);

    private RegistrationTrackUtils() {
    }

    /**
     * Stores tracking info for registered classes.
     *
     * @param info    info holder
     * @param prefix  source identity
     * @param classes items to append
     * @param fromAnnotation indicates class declaration in annotation
     */
    public static void fromClass(final List<String> info, final String prefix, final Class<?>[] classes, final boolean fromAnnotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Stores tracking info for registered instances.
     *
     * @param info      info holder
     * @param prefix    source identity
     * @param instances instances to append
     */
    public static void fromInstance(final List<String> info, final String prefix, final Object[] instances) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Store tracking info for recognized test class fields.
     *
     * @param info     info holder
     * @param prefix   source identity
     * @param fields   fields to append
     * @param instance test instance or null for static fields
     */
    public static void fromField(final List<String> info, final String prefix, final List<AnnotatedField<?, ?>> fields, final Object instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param field field
     * @return field description string
     */
    public static String getFieldDescriptor(final AnnotatedField<?, ?> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String buildSourceLocation(final String prefix) {
        final String source = StackUtils.getCallerSource(EXT_INFRA);
        return formatSourceLocation(prefix, source);
    }

    private static String formatSourceLocation(final String prefix, final String src) {
        return String.format("%-50s %s", prefix, src);
    }

    private static <T> void track(final List<String> info, final List<T> objects, final Function<T, Class> converter, final Function<T, String> marker) {
        for (T obj : objects) {
            final Class<?> cls = converter.apply(obj);
            final String className;
            // avoid showing ugly not informative class names for anonymous and lambda classes
            if (cls.isAnonymousClass() || cls.isSynthetic()) {
                className = "<lambda>";
            } else {
                className = RenderUtils.getClassName(cls);
            }
            info.add(String.format("%-30s \t%s", className, marker.apply(obj)));
        }
    }
}
