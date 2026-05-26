package ru.vyarus.guicey.gsp.app.rest.log;

import ru.vyarus.dropwizard.guice.module.installer.util.PathUtils;

/**
 * Gsp application hidden mapping. Appears when different rest prefix mapped to sub url (so root prefix resources
 * under the same sub url become hidden).
 *
 * @author Vyacheslav Rusakov
 * @since 05.12.2019
 */
public class HiddenViewPath extends MappedViewPath {

    private final String overridingMapping;

    /**
     * Create a hidden view path.
     *
     * @param path              rest path
     * @param mapping           sub path
     * @param prefix            rest prefix
     * @param overridingMapping mapping, overriding this path
     */
    public HiddenViewPath(final ViewPath path, final String mapping, final String prefix, final String overridingMapping) {
        super(path, mapping, prefix);
        this.overridingMapping = overridingMapping;
    }

    /**
     * Returned url never starts with slash, but always ends with slash.
     *
     * @return hiding mapping (sub url)
     */
    public String getOverridingMapping() {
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
