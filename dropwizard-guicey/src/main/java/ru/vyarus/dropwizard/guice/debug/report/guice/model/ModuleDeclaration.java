package ru.vyarus.dropwizard.guice.debug.report.guice.model;

import com.google.inject.Module;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Guice module descriptor.
 *
 * @author Vyacheslav Rusakov
 * @since 13.08.2019
 */
public class ModuleDeclaration {

    private Class type;

    private String parent;

    private final List<ModuleDeclaration> children = new ArrayList<>();

    private final List<BindingDeclaration> declarations = new ArrayList<>();

    private final List<String> markers = new ArrayList<>();

    private boolean privateModule;

    /**
     * @return module type
     */
    public Class getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param type module type
     */
    public void setType(final Class type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return parent module or null
     */
    public String getParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param parent parent module
     */
    public void setParent(final String parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return children modules
     */
    public List<ModuleDeclaration> getChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return declared bindings
     */
    public List<BindingDeclaration> getDeclarations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return module markers
     */
    public List<String> getMarkers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true for private module
     */
    public boolean isPrivateModule() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param privateModule true for private module
     */
    public void setPrivateModule(final boolean privateModule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true for synthetic module, collecting JIT bindings.
     */
    public boolean isJitModule() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(final Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
