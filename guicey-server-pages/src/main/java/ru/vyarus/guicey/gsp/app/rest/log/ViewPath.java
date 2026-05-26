package ru.vyarus.guicey.gsp.app.rest.log;

import com.google.common.collect.ComparisonChain;
import com.google.common.collect.Ordering;
import org.glassfish.jersey.server.model.Resource;
import org.glassfish.jersey.server.model.ResourceMethod;
import java.util.Comparator;

/**
 * Represents template rest method.
 *
 * @author Vyacheslav Rusakov
 * @since 03.12.2018
 */
public class ViewPath implements Comparable<ViewPath> {

    private final ResourceMethod method;

    private final Resource resource;

    private final Class<?> resourceType;

    private final String url;

    /**
     * Create a view path.
     *
     * @param method       method
     * @param resource     resource
     * @param resourceType resource class
     * @param url          url
     */
    public ViewPath(final ResourceMethod method, final Resource resource, final Class<?> resourceType, final String url) {
        this.method = method;
        this.resource = resource;
        this.resourceType = resourceType;
        this.url = url;
    }

    /**
     * @return resource method
     */
    public ResourceMethod getMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return resource
     */
    public Resource getResource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return resource class
     */
    public Class<?> getResourceType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return rest mapping url
     */
    public String getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(final ViewPath o) {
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
