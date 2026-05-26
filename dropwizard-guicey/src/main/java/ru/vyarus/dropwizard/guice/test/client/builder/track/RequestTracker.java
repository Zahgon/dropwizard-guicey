package ru.vyarus.dropwizard.guice.test.client.builder.track;

import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.client.WebTarget;
import jakarta.ws.rs.core.CacheControl;
import jakarta.ws.rs.core.Cookie;
import jakarta.ws.rs.ext.RuntimeDelegate;
import org.jspecify.annotations.Nullable;
import ru.vyarus.dropwizard.guice.test.client.builder.track.impl.TargetTracker;
import ru.vyarus.dropwizard.guice.test.client.builder.track.impl.TrackableData;
import ru.vyarus.dropwizard.guice.test.client.util.SourceAwareValue;
import ru.vyarus.java.generics.resolver.util.TypeToStringUtils;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Tracks jersey client api configuration. Could be used to record all applied changes for
 * {@link jakarta.ws.rs.client.WebTarget} and {@link jakarta.ws.rs.client.Invocation.Builder}.
 * <p>
 * Limitations: rx and async apis are not tracked. Also, invocation calls not handled, so for example, in case of
 * {@code buildGet().invoke(Some.class)}, requested mapping class would not be recorded because
 * {@link jakarta.ws.rs.client.Invocation} object is not tracked.
 * <p>
 * For example, to track real request configuration:
 * <pre><code>
 *     RequestTracker tracker = new RequestTracker();
 *     WebTarget target = tracker.track(originalTarget);
 *     target.path("..").request().get();
 *     // print changes to console
 *     System.out.println(tracker.getLog());
 * </code></pre>
 * <p>
 * {@link #track()} could be used to record modifications for a target mock. This could be used to test
 * request configuration api (when only applied changes must be verified).
 * <p>
 * {@link Runnable} could be used to execute something just before request execution (when all data collected):
 * <pre><code>
 *      RequestTracker tracker = new RequestTracker()'
 *      WebTarget target = tracker.track(originalTarget, ()-> System.out.println(tracker.getLog()));
 * </code></pre>
 * <p>
 * Tracker could be resolved from tarcked {@link jakarta.ws.rs.client.WebTarget} and
 * {@link jakarta.ws.rs.client.Invocation.Builder} objects with
 * {@link #lookupTracker(jakarta.ws.rs.client.WebTarget)} and
 * {@link #lookupTracker(jakarta.ws.rs.client.Invocation.Builder)}.
 *
 * @author Vyacheslav Rusakov
 * @since 04.10.2025
 */
public class RequestTracker {

    private RequestData data;

    /**
     * Lookup tracker in request builder object.
     *
     * @param object request object
     * @return tracker or null if the object doesn't support tracking
     */
    public static Optional<RequestTracker> lookupTracker(final WebTarget object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Lookup tracker in request builder object.
     *
     * @param object request object
     * @return tracker or null if the object doesn't support tracking
     */
    public static Optional<RequestTracker> lookupTracker(final Invocation.Builder object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Record request changes without actual request execution. Useful for testing apis, modifying request.
     * Use mocker {@link jakarta.ws.rs.client.WebTarget} inside
     * ({@link ru.vyarus.dropwizard.guice.test.client.builder.track.impl.mock.TargetMock}) which does not implement
     * request processing methods (just accept configuration).
     *
     * @return tracked target
     */
    public WebTarget track() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Record request changes without actual request execution. Useful for testing apis, modifying request.
     * Use mocker {@link jakarta.ws.rs.client.WebTarget} inside
     * ({@link ru.vyarus.dropwizard.guice.test.client.builder.track.impl.mock.TargetMock}) which does not implement
     * request processing methods (just accept configuration).
     *
     * @param preRequestAction action to execute before request execution (could be used to log changes)
     * @return tracked target
     */
    public WebTarget track(@Nullable final Runnable preRequestAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Track real request. Useful to track request configuration (with sources).
     * <p>
     * IMPORTANT: tracked target object can't be re-used (it does not create new target instances for each call
     * (whereas original target is correctly re-created).
     *
     * @param target original web target
     * @return tracked target
     */
    public WebTarget track(final WebTarget target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Track real request. Useful to track request configuration (with sources).
     * <p>
     * IMPORTANT: tracked target object can't be re-used (it does not create new target instances for each call
     * (whereas original target is correctly re-created).
     *
     * @param target           original web target
     * @param preRequestAction action to execute before request execution (could be used to log changes)
     * @return tracked target
     */
    public WebTarget track(final WebTarget target, @Nullable final Runnable preRequestAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ------------------------------------------------------------------------ TRACKED DATA
    /**
     * {@link jakarta.ws.rs.client.WebTarget#queryParam(String, Object...)}.
     * <p>
     * Note: returned value may contain array if multiple values configured.
     *
     * @return applied query params
     */
    public Map<String, Object> getQueryParams() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@link jakarta.ws.rs.client.WebTarget#matrixParam(String, Object...)}.
     * <p>
     * Note: returned value may contain array if multiple values configured.
     *
     * @return applied matric params
     */
    public Map<String, Object> getMatrixParams() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@link jakarta.ws.rs.client.WebTarget#resolveTemplate(String, Object)} (and all other variations).
     * <p>
     * See {@link RequestData#getPathParams()} for encoding info.
     *
     * @return applied path params
     */
    public Map<String, Object> getPathParams() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@link jakarta.ws.rs.client.Invocation.Builder#header(String, Object)}.
     *
     * @return applied headers
     */
    public Map<String, Object> getHeaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@link jakarta.ws.rs.client.Invocation.Builder#cookie(String, String)}.
     *
     * @return applied cookies
     */
    public Map<String, Cookie> getCookies() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@link jakarta.ws.rs.client.WebTarget#property(String, Object)},
     * {@link jakarta.ws.rs.client.Invocation.Builder#property(String, Object)}.
     *
     * @return applied properties
     */
    public Map<String, Object> getProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@link jakarta.ws.rs.client.WebTarget#register(Class)}.
     * <p>
     * Values in returned map could be a class or instance (if instance was used for configuration).
     * <p>
     * See {@link RequestData#getExtensions()} for applied contracts.
     *
     * @return applied extensions
     */
    public Map<Class<?>, Object> getExtensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@link jakarta.ws.rs.client.WebTarget#path(String)}.
     * <p>
     * NOTE: does not count {@link jakarta.ws.rs.client.WebTarget#getUriBuilder()} changes.
     *
     * @return applied paths
     */
    public List<String> getPaths() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@link jakarta.ws.rs.client.WebTarget#request(String...)},
     * {@link jakarta.ws.rs.client.Invocation.Builder#accept(String...)}.
     *
     * @return applied expected response types
     */
    public List<String> getAcceptHeader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@link jakarta.ws.rs.client.Invocation.Builder#acceptLanguage(String...)}.
     *
     * @return applied expected languages
     */
    public List<String> getLanguageHeader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@link jakarta.ws.rs.client.Invocation.Builder#acceptEncoding(String...)}.
     *
     * @return applied expected encodings
     */
    public List<String> getEncodingHeader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@link jakarta.ws.rs.client.Invocation.Builder#cacheControl(jakarta.ws.rs.core.CacheControl)}.
     *
     * @return applied cache control object (cache header)
     * @see #getCacheHeader()
     */
    public CacheControl getCache() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@link jakarta.ws.rs.client.Invocation.Builder#cacheControl(jakarta.ws.rs.core.CacheControl)}.
     *
     * @return applied cache header
     * @see #getCache()
     */
    public String getCacheHeader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@link jakarta.ws.rs.client.Invocation.Builder#method(String)} and shortcuts like
     * {@link jakarta.ws.rs.client.Invocation.Builder#get()}.
     *
     * @return request HTTP method or null (if request method wasn't configred)
     */
    @Nullable
    public String getHttpMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@link jakarta.ws.rs.client.Invocation.Builder#method(String, jakarta.ws.rs.client.Entity)} and shortcuts like
     * {@link jakarta.ws.rs.client.Invocation.Builder#post(jakarta.ws.rs.client.Entity)}.
     *
     * @return request entity or null
     */
    @Nullable
    public Entity<?> getEntity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Result mapping from apis like {@link jakarta.ws.rs.client.Invocation.Builder#get(Class)}.
     *
     * @return result mapping type or null
     */
    @Nullable
    public Type getResultMapping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Result mapping from apis like {@link jakarta.ws.rs.client.Invocation.Builder#get(Class)}.
     *
     * @return result class (for {@link jakarta.ws.rs.core.GenericType} it would be just a root class without generics)
     */
    @Nullable
    public Class<?> getResultMappingClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Result mapping from apis like {@link jakarta.ws.rs.client.Invocation.Builder#get(Class)}.
     *
     * @return string representation of resulted type, including generics (like "List&lt;Something&gt;")
     */
    @Nullable
    public String getResultMappingString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@link jakarta.ws.rs.client.WebTarget#getUri()}.
     * <p>
     * Url is recorded only after invocation builder creation with {@link jakarta.ws.rs.client.WebTarget#request()}.
     *
     * @return the resulted url or null
     */
    @Nullable
    public String getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Log shows what changed, where and at what order.
     *
     * @return request modifications log (with source references)
     */
    public String getLog() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Could be used when modification source data is also required (shortcuts above remove modification source info).
     *
     * @return raw collected data object
     */
    public RequestData getRawData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Optional<RequestTracker> getTracker(final Object object) {
        return Optional.ofNullable(object instanceof TrackableData ? ((TrackableData) object).getTracker() : null);
    }
}
