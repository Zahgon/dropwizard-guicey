package ru.vyarus.dropwizard.guice.debug.report.guice.util;

import com.google.inject.Binding;
import com.google.inject.Key;
import com.google.inject.Module;
import com.google.inject.internal.util.StackTraceElements;
import com.google.inject.spi.Element;
import com.google.inject.spi.ElementSource;
import ru.vyarus.dropwizard.guice.debug.report.guice.model.BindingDeclaration;
import ru.vyarus.dropwizard.guice.debug.report.guice.model.ModuleDeclaration;
import ru.vyarus.dropwizard.guice.debug.report.guice.util.visitor.GuiceScopingVisitor;
import ru.vyarus.dropwizard.guice.module.installer.feature.eager.EagerSingleton;
import ru.vyarus.java.generics.resolver.util.TypeToStringUtils;
import ru.vyarus.java.generics.resolver.util.map.EmptyGenericsMap;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.*;
import java.util.function.Consumer;

/**
 * Utilities for parsed guice model analysis.
 *
 * @author Vyacheslav Rusakov
 * @since 15.08.2019
 */
public final class GuiceModelUtils {

    private static final GuiceScopingVisitor SCOPE_DETECTOR = new GuiceScopingVisitor();

    private GuiceModelUtils() {
    }

    /**
     * @param modules modules tree
     * @return list of module classes, used in tree or empty list
     */
    public static List<Class> getModules(final List<ModuleDeclaration> modules) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param modules modules tree
     * @return index of bindings with non null key or empty map
     */
    public static Map<Key, BindingDeclaration> index(final List<ModuleDeclaration> modules) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Applies callback to all modules in tree.
     *
     * @param modules  modules tree
     * @param consumer callback
     */
    public static void visit(final List<ModuleDeclaration> modules, final Consumer<ModuleDeclaration> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Applies callback to all bindings in tree.
     *
     * @param modules  modules tree
     * @param consumer callback
     */
    public static void visitBindings(final List<ModuleDeclaration> modules, final Consumer<BindingDeclaration> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Detects binding scope.
     *
     * @param binding binding
     * @return binding scope
     */
    public static Class<? extends Annotation> getScope(final Binding<?> binding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param key guice binding key
     * @return string representation for key or "-" if key is null
     */
    public static String renderKey(final Key key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * NOTE: this will work only for elements, parsed with SPI api, and not for real bindings!
     *
     * @param element guice binding element
     * @return element declaration stacktrace element
     */
    public static StackTraceElement getDeclarationSource(final Element element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Render element declaration source.
     *
     * @param element guice element
     * @return element declaration source or null
     */
    public static String renderSource(final Element element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
