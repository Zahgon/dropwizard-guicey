package ru.vyarus.dropwizard.guice.test.client.builder.track;

import com.google.common.collect.ImmutableList;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.CacheControl;
import jakarta.ws.rs.core.Cookie;
import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.MultivaluedMap;
import jakarta.ws.rs.ext.RuntimeDelegate;
import org.jspecify.annotations.Nullable;
import ru.vyarus.dropwizard.guice.debug.util.RenderUtils;
import ru.vyarus.dropwizard.guice.module.installer.util.StackUtils;
import ru.vyarus.dropwizard.guice.test.client.ResourceClient;
import ru.vyarus.dropwizard.guice.test.client.TestClient;
import ru.vyarus.dropwizard.guice.test.client.builder.TestClientDefaults;
import ru.vyarus.dropwizard.guice.test.client.builder.TestClientRequestBuilder;
import ru.vyarus.dropwizard.guice.test.client.builder.track.impl.BuilderTracker;
import ru.vyarus.dropwizard.guice.test.client.builder.track.impl.TargetTracker;
import ru.vyarus.dropwizard.guice.test.client.builder.track.impl.UriBuilderTracker;
import ru.vyarus.dropwizard.guice.test.client.builder.util.RequestModifierSource;
import ru.vyarus.dropwizard.guice.test.client.util.SourceAwareValue;
import ru.vyarus.java.generics.resolver.util.TypeToStringUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Recorder request configuration data. Each applied value is recorded with an application source (line).
 * <p>
 * All values tracked with the recorded configuration source (source line, called method), that's why all values are
 * wrapped with {@link ru.vyarus.dropwizard.guice.test.client.util.SourceAwareValue}.
 *
 * @author Vyacheslav Rusakov
 * @since 04.10.2025
 */
@SuppressWarnings({ "PMD.GodClass", "PMD.AvoidFieldNameMatchingMethodName", "PMD.TooManyMethods" })
public class RequestData {

    private static final List<Class<?>> INFRA = ImmutableList.of(TestClientRequestBuilder.class, TestClientDefaults.class, TestClient.class, ResourceClient.class, RequestModifierSource.class, TargetTracker.class, BuilderTracker.class, UriBuilderTracker.class, RequestData.class);

    private static final String DBL_TAB = "\t\t";

    private final Runnable preRequestAction;

    @SuppressWarnings("PMD.AvoidStringBufferField")
    private final StringBuilder log = new StringBuilder();

    private final Map<String, SourceAwareValue<Object>> queryParams = new LinkedHashMap<>();

    private final Map<String, SourceAwareValue<Object>> matrixParams = new LinkedHashMap<>();

    private final List<SourceAwareValue<PathParam>> pathParams = new ArrayList<>();

    private final Map<String, SourceAwareValue<Object>> headers = new LinkedHashMap<>();

    private final Map<String, SourceAwareValue<Cookie>> cookies = new LinkedHashMap<>();

    private final Map<String, SourceAwareValue<Object>> properties = new LinkedHashMap<>();

    private final Map<Class<?>, SourceAwareValue<Extension>> extensions = new LinkedHashMap<>();

    private final List<SourceAwareValue<String>> paths = new ArrayList<>();

    private SourceAwareValue<String[]> acceptHeader;

    private SourceAwareValue<String[]> languageHeader;

    private SourceAwareValue<String[]> encodingHeader;

    private SourceAwareValue<CacheControl> cache;

    private SourceAwareValue<String> method;

    private SourceAwareValue<Entity<?>> entity;

    private SourceAwareValue<GenericType<?>> resultMapping;

    private String url;

    /**
     * Create a request data object.
     *
     * @param preRequestAction action to be performed before request execution (e.g. logging)
     */
    public RequestData(@Nullable final Runnable preRequestAction) {
        this.preRequestAction = preRequestAction;
    }

    // -------------------------------------------------------------- SETTERS
    /**
     * Record path configuration {@link jakarta.ws.rs.client.WebTarget#path(String)}.
     *
     * @param path provided path
     */
    public void path(final String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Record path param {@link jakarta.ws.rs.client.WebTarget#resolveTemplate(String, Object)}
     * (and all other variations).
     *
     * @param name              param name
     * @param value             param value
     * @param encodeSlashInPath true if slash encoding required
     * @param encoded           true if value already encoded
     */
    public void resolveTemplate(final String name, final Object value, final boolean encodeSlashInPath, final boolean encoded) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Record multiple path params {@link jakarta.ws.rs.client.WebTarget#resolveTemplates(java.util.Map)}
     * (and all other variations).
     *
     * @param value             path parameters
     * @param encodeSlashInPath true if slash encoding required
     * @param encoded           true if values already encoded
     */
    public void resolveTemplates(final Map<String, Object> value, final boolean encodeSlashInPath, final boolean encoded) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Record matric param {@link jakarta.ws.rs.client.WebTarget#matrixParam(String, Object...)}.
     *
     * @param name  param name
     * @param value param values
     */
    public void matrixParam(final String name, final Object... value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Record query param {@link jakarta.ws.rs.client.WebTarget#queryParam(String, Object...)}.
     *
     * @param name  param name
     * @param value param values
     */
    public void queryParam(final String name, final Object... value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Expected response type {@link jakarta.ws.rs.client.WebTarget#request(String...)},
     * {@link jakarta.ws.rs.client.Invocation.Builder#accept(String...)}.
     *
     * @param value response types
     */
    public void accept(final String... value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Record property {@link jakarta.ws.rs.client.WebTarget#property(String, Object)},
     * {@link jakarta.ws.rs.client.Invocation.Builder#property(String, Object)}.
     *
     * @param name  property name
     * @param value property value
     */
    public void property(final String name, final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Record extension (by class or instance) {@link jakarta.ws.rs.client.WebTarget#register(Class)}.
     *
     * @param value     extension class or instance
     * @param priority  priority
     * @param contracts constracts
     */
    public void register(final Object value, final int priority, final Class<?>... contracts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Record extension (by class or instance) {@link jakarta.ws.rs.client.WebTarget#register(Object, java.util.Map)}.
     *
     * @param value     extension class or instance
     * @param contracts contracts with priority
     */
    public void register(final Object value, final Map<Class<?>, Integer> contracts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Record http method {@link jakarta.ws.rs.client.Invocation.Builder#method(String)} and shortcuts like
     * {@link jakarta.ws.rs.client.Invocation.Builder#get()}.
     *
     * @param method http method
     * @param entity entity
     */
    public void method(final String method, @Nullable final Entity<?> entity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Record http method {@link jakarta.ws.rs.client.Invocation.Builder#method(String)} and shortcuts like
     * {@link jakarta.ws.rs.client.Invocation.Builder#get(Class)}.
     *
     * @param method       http method
     * @param entity       entity
     * @param responseType requested response mapping
     */
    public void method(final String method, @Nullable final Entity<?> entity, @Nullable final Class<?> responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Record http method {@link jakarta.ws.rs.client.Invocation.Builder#method(String)} and shortcuts like
     * {@link jakarta.ws.rs.client.Invocation.Builder#get(jakarta.ws.rs.core.GenericType)}.
     *
     * @param method       http method
     * @param entity       entity
     * @param responseType requested response mapping
     */
    public void method(final String method, @Nullable final Entity<?> entity, @Nullable final GenericType<?> responseType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Register required language {@link jakarta.ws.rs.client.Invocation.Builder#acceptLanguage(String...)}.
     *
     * @param value required languages
     */
    public void language(final String... value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Register required encoding {@link jakarta.ws.rs.client.Invocation.Builder#acceptEncoding(String...)}.
     *
     * @param value required encodings
     */
    public void encoding(final String... value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Register cookie {@link jakarta.ws.rs.client.Invocation.Builder#cookie(String, String)}.
     *
     * @param value cookie
     */
    public void cookie(final Cookie value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Register cache control
     * {@link jakarta.ws.rs.client.Invocation.Builder#cacheControl(jakarta.ws.rs.core.CacheControl)}.
     *
     * @param value cache control
     */
    public void cacheControl(final CacheControl value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Register header {@link jakarta.ws.rs.client.Invocation.Builder#header(String, Object)}.
     *
     * @param name  header name
     * @param value header value
     */
    public void header(final String name, final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Record multiple headers
     * {@link jakarta.ws.rs.client.Invocation.Builder#headers(jakarta.ws.rs.core.MultivaluedMap)}.
     *
     * @param value headers
     */
    public void headers(final MultivaluedMap<String, Object> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Record target url. Called after {@link jakarta.ws.rs.client.WebTarget#request()}.
     *
     * @param url url
     */
    public void url(final String url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -------------------------------------------------------------- GETTERS
    /**
     * @return query params
     */
    public Map<String, SourceAwareValue<Object>> getQueryParams() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return matric params
     */
    public Map<String, SourceAwareValue<Object>> getMatrixParams() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return path params
     */
    public List<SourceAwareValue<PathParam>> getPathParams() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return headers
     */
    public Map<String, SourceAwareValue<Object>> getHeaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return cookies
     */
    public Map<String, SourceAwareValue<Cookie>> getCookies() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return properties
     */
    public Map<String, SourceAwareValue<Object>> getProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return extensions
     */
    public Map<Class<?>, SourceAwareValue<Extension>> getExtensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return paths
     */
    public List<SourceAwareValue<String>> getPaths() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return accept header values
     */
    @Nullable
    public SourceAwareValue<String[]> getAcceptHeader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return accept language header values
     */
    @Nullable
    public SourceAwareValue<String[]> getLanguageHeader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return accept encoding header values
     */
    @Nullable
    public SourceAwareValue<String[]> getEncodingHeader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return cache control header value
     */
    @Nullable
    public SourceAwareValue<CacheControl> getCache() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return called http method
     */
    @Nullable
    public SourceAwareValue<String> getMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return used entity
     */
    @Nullable
    public SourceAwareValue<Entity<?>> getEntity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Covers both {@link java.lang.Class} and {@link jakarta.ws.rs.core.GenericType} options (in case of class,
     * use generic type constructor).
     *
     * @return result mapping (if specified)
     */
    @Nullable
    public SourceAwareValue<GenericType<?>> getResultMapping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return target url
     */
    @Nullable
    public String getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return modifications log
     */
    public String getLog() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getCallSource() {
        return StackUtils.getCallerSource(INFRA);
    }

    @SuppressFBWarnings("VA_FORMAT_STRING_USES_NEWLINE")
    private void trace(final String title, final String value, final String source) {
        log.append(String.format("\t%-40s  %s\n\t\t%s\n\n", title, source == null ? "" : source, value.startsWith(DBL_TAB) ? value.substring(2) : value));
    }

    private String toStringMap(final Map<?, ?> map, final String prefix) {
        return map.entrySet().stream().map(entry -> String.format("%s%s=%s", prefix, entry.getKey() instanceof Class ? RenderUtils.renderClassLine((Class<?>) entry.getKey()) : entry.getKey(), entry.getValue())).collect(Collectors.joining("\n"));
    }

    private <T> SourceAwareValue<T> value(final T supplier) {
        return new SourceAwareValue<>(() -> supplier, getCallSource());
    }

    private void beforeRequest() {
        if (preRequestAction != null) {
            preRequestAction.run();
        }
    }

    /**
     * Path parameter.
     */
    public static class PathParam {

        private final String name;

        private final Object value;

        private final boolean encodeSlashInPath;

        private final boolean encoded;

        /**
         * Create a parameter info object.
         *
         * @param name              param name
         * @param value             param value
         * @param encodeSlashInPath true to encode slashes
         * @param encoded           true if value is already encoded
         */
        public PathParam(final String name, final Object value, final boolean encodeSlashInPath, final boolean encoded) {
            this.name = name;
            this.value = value;
            this.encodeSlashInPath = encodeSlashInPath;
            this.encoded = encoded;
        }

        /**
         * @return param name
         */
        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * @return param value
         */
        public Object getValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * @return true if slashes encoding is required
         */
        public boolean isEncodeSlashInPath() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * @return true if value already encoded
         */
        public boolean isEncoded() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Extension info.
     */
    public static class Extension {

        private final Class<?> type;

        private final Object value;

        private final Map<Class<?>, Integer> contracts;

        /**
         * Create extension info.
         *
         * @param type      extension class
         * @param value     extension instance or clas
         * @param priority  priority
         * @param contracts extension contracts
         */
        public Extension(final Class<?> type, final Object value, final int priority, final Class<?>... contracts) {
            this.type = type;
            this.value = value;
            this.contracts = new HashMap<>();
            for (Class<?> contract : contracts) {
                this.contracts.put(contract, priority);
            }
        }

        /**
         * Create extension info.
         *
         * @param type      extension class
         * @param value     extension instance or clas
         * @param contracts extension contracts with priority
         */
        public Extension(final Class<?> type, final Object value, final Map<Class<?>, Integer> contracts) {
            this.type = type;
            this.value = value;
            this.contracts = contracts;
        }

        /**
         * @return extension class
         */
        public Class<?> getType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * @return extension instance or class
         */
        public Object getValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * @return extension contracts with priority
         */
        public Map<Class<?>, Integer> getContracts() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
