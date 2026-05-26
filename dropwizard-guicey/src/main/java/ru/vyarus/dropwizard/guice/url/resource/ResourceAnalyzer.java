package ru.vyarus.dropwizard.guice.url.resource;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.HttpMethod;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import ru.vyarus.dropwizard.guice.module.installer.util.PathUtils;
import ru.vyarus.dropwizard.guice.url.model.MethodCall;
import ru.vyarus.dropwizard.guice.url.model.ResourceMethodInfo;
import ru.vyarus.dropwizard.guice.url.resource.params.MethodParametersAnalyzer;
import ru.vyarus.dropwizard.guice.url.util.Caller;
import ru.vyarus.dropwizard.guice.url.util.MultipartParamsSupport;
import ru.vyarus.java.generics.resolver.GenericsResolver;
import ru.vyarus.java.generics.resolver.util.TypeToStringUtils;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Utility to search jersey annotations on resource class. Jersey assumes that all annotations are declared on
 * the same method! This could be a superclass method or implemented interface.
 *
 * @author Vyacheslav Rusakov
 * @since 25.09.2025
 */
@SuppressWarnings("PMD.GodClass")
public final class ResourceAnalyzer {

    private ResourceAnalyzer() {
    }

    /**
     * Check that provided method belongs to resource class hierarchy (it might be superclass method or interface
     * method).
     *
     * @param resource resource class
     * @param method   target method to verify
     */
    public static void validateResourceMethod(final Class<?> resource, final Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Search for {@link Path} annotation on resource class or it's superclasses or interfaces.
     * <p>
     * The result is normalized: will always start with slash and will never end with slash
     * (simpler for concatenation).
     *
     * @param resource resource class to analyze
     * @return path annotation value
     * @throws IllegalStateException if path annotation is not found on a resource or any of it's super classes and
     *                               interfaces
     */
    public static String getResourcePath(final Class<?> resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Search for the actual annotated method (could be superclass or interface) and read the configured path.
     * <p>
     * The result is normalized: will always start with slash and will never end with slash
     * (simpler for concatenation).
     *
     * @param method resource method
     * @return value of {@link jakarta.ws.rs.Path} annotation on metho
     * @throws java.lang.IllegalStateException if annotation not found
     */
    public static String getMethodPath(final Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Search for resource method {@code @Path} annotation. If multiple methods selected, will select method
     * without arguments. If there is no matching no-args method found throws exception (about multiple methods found).
     *
     * @param resource resource class
     * @param method   method name
     * @return resource method {@code @Path} annotation value
     * @throws java.lang.IllegalStateException if method with annotations not found
     */
    public static String getMethodPath(final Class<?> resource, final String method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Search for the actual resource annotations source (might be superclass of interface).
     *
     * @param resource resource class
     * @return resource class or its superclass or interface where {@link jakarta.ws.rs.Path} annotation declared
     */
    public static Class<?> findAnnotatedResource(final Class<?> resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Shortcut for {@code class.getMethod(Par1.class, Par2.class)}.
     *
     * @param resource   resource class
     * @param methodName method name
     * @param parameters method parameter types
     * @return method instance
     * @throws java.lang.IllegalStateException when method not found
     */
    public static Method findMethod(final Class<?> resource, final String methodName, final Class<?>... parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Search for method with provided name in resource. If multiple methods selected, will select method
     * without arguments. If there is no matching no-args method found throws exception (about multiple methods found).
     * This no-args behavior is required to comply with arguments-based search (it would be otherwise impossible
     * to search for no-args method).
     * <p>
     * Returned method might be not the resource method, but a super method from a subclass or interface,
     * where jersey annotations declared.
     *
     * @param resource resource clas
     * @param method   method name
     * @return resource method with jersey annotations
     * @throws java.lang.IllegalStateException if the method is not found or multiple methods found
     */
    public static Method findMethod(final Class<?> resource, final String method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Search method, annotated with {@link jakarta.ws.rs.Path}. Jersey supports declaring annotations in
     * superclass or on interface, so the resource method may miss actual annotations.
     *
     * @param method method to search annotated for
     * @return annotated method
     * @throws java.lang.IllegalStateException if method with annotations not found
     */
    public static Method findAnnotatedMethod(final Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if provided method is annotated with jersey annotations. Http methods must have http method
     * annotation (like {@link jakarta.ws.rs.GET}), but may lack {@link jakarta.ws.rs.Path} annotation.
     * Sub-resource lookup method must have {@link Path annotation}. So target method must be checked to contain
     * one of possible annotations.
     * <p>
     * Note that it is impossible to have Path and http method annotation on different methods (jersey requirement).
     *
     * @param method method to check
     * @return true if method contains jersey annotations
     */
    public static boolean isJerseyAnnotated(final Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Resolve http method by searching for method annotations like {@link jakarta.ws.rs.GET} or
     * {@link jakarta.ws.rs.POST}.
     * <p>
     * WARNING: does not search the correct annotated method (see
     * {@link #findAnnotatedMethod(java.lang.reflect.Method)}) - assumed correct method was already found.
     *
     * @param method method to read annotations on
     * @return http method string (from method annotations)
     * @throws java.lang.IllegalStateException if annotation not found
     */
    public static String findHttpMethod(final Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Search http annotations on method (like {@link jakarta.ws.rs.GET}).
     *
     * @param method method to find annotation on
     * @return http method or null
     */
    public static Optional<String> getHttpMethod(final Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Use resource method call to collect data, required to call this rest method (like method path, query or path
     * params). Method associate provided method arguments with data required for call (like pre-declared
     * query or path params).
     * <p>
     * Provided consumer must call one resource method with any arguments:
     * {@code analyzeMethod(Res.class, Res mock -> mock.someMethod(12, "foo", null))}
     * where resource method is:
     * {@code Response someMethod(@QueryParam("p1") int p1, @PathParam("pp") String pp, @Context UriInfo info}.
     * From the call above we can:
     * <ul>
     *     <li>find {@link java.nio.file.Path} method annotation to get the path</li>
     *     <li>find http method annotation</li>
     *     <li>record required query param value: p1=12</li>
     *     <li>record required path param value: pp="foo"</li>
     * </ul>
     * <p>
     * Sub method calls assumed to be a sub-resource calls like {@code resource.subResource(args).method(args)}.
     * For sub-resource calls, returned info will contain root resource as base resource, but resource method
     * path will include all paths from locator methods (class-level {@link jakarta.ws.rs.Path} annotation is
     * ignored for sub-resources!).
     *
     * @param resource resource class
     * @param consumer consumer calling exactly one resource method
     * @param <T>      resource type
     * @return method analysis info
     */
    public static <T> ResourceMethodInfo analyzeMethodCall(final Class<T> resource, final Caller<T> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Analyze resource method, using method call arguments. Recognize query params, path params, headers, cookies,
     * etc. from method parameter annotations for non-null arguments.
     * <p>
     * Sub method calls assumed to be a sub-resource calls like {@code resource.subResource(args).method(args)}.
     * For sub-resource calls, returned info will contain root resource as base resource, but resource method
     * path will include all paths from locator methods (class-level {@link jakarta.ws.rs.Path} annotation is
     * ignored for sub-resources!).
     * <p>
     * Method call could be intercepted with
     * {@link ResourceMethodLookup#getMethodCalls(Class, ru.vyarus.dropwizard.guice.url.util.Caller)}.
     *
     * @param call intercepted method call
     * @return analysis result
     */
    public static ResourceMethodInfo analyzeMethodCall(final MethodCall call) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Analyze method call, ignoring sub calls {@link MethodCall#getSubCall()}.
     * See {@link #analyzeMethodCall(MethodCall)} for complete analysis.
     *
     * @param call method call
     * @return single call analysis info
     */
    public static ResourceMethodInfo analyzeSingleCall(final MethodCall call) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Optional<Class<?>> getAnnotatedResource(final Class<?> resource) {
        Path ann = resource.getAnnotation(Path.class);
        Class<?> res = resource;
        if (ann == null) {
            // try to search in superclasses and interfaces
            for (Class<?> type : GenericsResolver.resolve(resource).getGenericsInfo().getComposingTypes()) {
                ann = type.getAnnotation(Path.class);
                if (ann != null) {
                    res = type;
                    break;
                }
            }
        }
        return Optional.ofNullable(ann == null ? null : res);
    }

    private static void detectMediaTypes(final ResourceMethodInfo info, final Class<?> resource, final Method method) {
        Consumes consumes = method.getAnnotation(Consumes.class);
        Produces produces = method.getAnnotation(Produces.class);
        if (consumes == null) {
            consumes = resource.getAnnotation(Consumes.class);
        }
        if (produces == null) {
            produces = resource.getAnnotation(Produces.class);
        }
        if (consumes != null) {
            Collections.addAll(info.getConsumes(), consumes.value());
            // clear default
            info.getConsumes().remove("*/*");
        }
        if (produces != null) {
            Collections.addAll(info.getProduces(), produces.value());
            // clear default
            info.getProduces().remove("*/*");
        }
    }
}
