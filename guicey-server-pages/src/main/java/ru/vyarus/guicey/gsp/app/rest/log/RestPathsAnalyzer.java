package ru.vyarus.guicey.gsp.app.rest.log;

import com.fasterxml.classmate.ResolvedType;
import com.fasterxml.classmate.TypeResolver;
import io.dropwizard.jersey.DropwizardResourceConfig;
import org.glassfish.jersey.server.model.Resource;
import org.glassfish.jersey.server.model.ResourceMethod;
import ru.vyarus.dropwizard.guice.module.installer.util.PathUtils;
import ru.vyarus.guicey.gsp.views.template.Template;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

/**
 * Collects template resources for logging. Implementation is a copy of dropwizard's own logging from
 * {@link DropwizardResourceConfig} (which can't be used directly).
 *
 * @author Vyacheslav Rusakov
 * @since 06.12.2018
 */
public class RestPathsAnalyzer {

    private static final TypeResolver TYPE_RESOLVER = new TypeResolver();

    private final Set<ViewPath> paths = new HashSet<>();

    /**
     * Collects all registered template resource paths for console logging.
     *
     * @param config dropwizard resources configuration object
     * @return analyzer instance with all found template resources
     */
    public static RestPathsAnalyzer build(final DropwizardResourceConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param app application name
     * @return rest paths of required app
     */
    public Set<ViewPath> select(final String app) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void populate(final String rootPath, final Class<?> klass, final boolean isLocator, final Resource resource, final Set<ViewPath> handles) {
        String basePath = rootPath;
        if (!isLocator) {
            basePath = PathUtils.path(rootPath, resource.getPath());
        }
        for (ResourceMethod method : resource.getResourceMethods()) {
            // map direct resource methods
            handles.add(new ViewPath(method, resource, klass, basePath));
        }
        for (Resource childResource : resource.getChildResources()) {
            for (ResourceMethod method : childResource.getAllMethods()) {
                if (method.getType() == ResourceMethod.JaxrsType.RESOURCE_METHOD) {
                    final String path = PathUtils.path(basePath, childResource.getPath());
                    handles.add(new ViewPath(method, childResource, klass, path));
                } else if (method.getType() == ResourceMethod.JaxrsType.SUB_RESOURCE_LOCATOR) {
                    final String path = PathUtils.path(basePath, childResource.getPath());
                    final ResolvedType responseType = TYPE_RESOLVER.resolve(method.getInvocable().getResponseType());
                    final Class<?> erasedType = !responseType.getTypeBindings().isEmpty() ? responseType.getTypeBindings().getBoundType(0).getErasedType() : responseType.getErasedType();
                    final Resource erasedTypeResource = Resource.from(erasedType);
                    if (erasedTypeResource == null) {
                        handles.add(new ViewPath(method, childResource, erasedType, path));
                    } else {
                        populate(path, erasedType, true, erasedTypeResource, handles);
                    }
                }
            }
        }
    }
}
