package ru.vyarus.dropwizard.guice.debug.report.guice.model;

import com.google.common.base.Preconditions;
import com.google.inject.Key;
import ru.vyarus.dropwizard.guice.debug.report.guice.util.GuiceModelUtils;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Guice binding declaration.
 *
 * @author Vyacheslav Rusakov
 * @since 13.08.2019
 */
public class BindingDeclaration {

    private final DeclarationType type;

    // not Element because extensions (servlets, multibindings) use different declaration types
    private final Object element;

    private Key key;

    private Key target;

    private String providedBy;

    // for scope bindings only scope set
    private Class<? extends Annotation> scope;

    private String source;

    private int sourceLine;

    // type listener, provision listener or aop interceptors declaration bindings (no other keys)
    // for other bindings contains strings with additional data (e.g. pattern for filters)
    private List<?> special;

    private final List<String> markers = new ArrayList<>();

    private String module;

    /**
     * Create binding declaration.
     *
     * @param type    binding type
     * @param element binding element
     */
    public BindingDeclaration(final DeclarationType type, final Object element) {
        Preconditions.checkState(type.getType().isAssignableFrom(element.getClass()), "%s requires %s, but %s binding provided", type.name(), type.getType().getSimpleName(), element.getClass().getSimpleName());
        this.type = type;
        this.element = element;
    }

    /**
     * @return binding type
     */
    public DeclarationType getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return binding element
     */
    public Object getElement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return binding key
     */
    public Key getKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param key binding key
     */
    public void setKey(final Key key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return target key for linked bindings or null
     */
    public Key getTarget() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param target target key
     */
    public void setTarget(final Key target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return provider key (render) or another provider identity, otherwise null
     */
    public String getProvidedBy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param providedBy rendered provider key or another provider identity
     */
    public void setProvidedBy(final String providedBy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return binding scope
     */
    public Class<? extends Annotation> getScope() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param scope binding scope
     */
    public void setScope(final Class<? extends Annotation> scope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return binding declaration source
     */
    public String getSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param source binding declaration source
     */
    public void setSource(final String source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return binding declaration source line
     */
    public int getSourceLine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param sourceLine binding declaration source line
     */
    public void setSourceLine(final int sourceLine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return additional binding data (type listener, provision listener or aop interceptors declaration bindings.
     * etc.)
     */
    public List<?> getSpecial() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param special special binding data
     */
    public void setSpecial(final List<?> special) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return binding markers (OVERRIDE, OVERRIDDEN, EXTENSION, REMOVED)
     */
    public List<String> getMarkers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return module name
     */
    public String getModule() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param module module name
     */
    public void setModule(final String module) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(final Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
