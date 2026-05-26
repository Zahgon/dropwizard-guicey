package ru.vyarus.dropwizard.guice.test.client.builder;

import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.client.WebTarget;
import jakarta.ws.rs.core.CacheControl;
import jakarta.ws.rs.core.Cookie;
import jakarta.ws.rs.ext.RuntimeDelegate;
import org.jspecify.annotations.Nullable;
import ru.vyarus.dropwizard.guice.test.client.builder.track.RequestTracker;
import ru.vyarus.dropwizard.guice.test.client.builder.util.RequestModifierSource;
import ru.vyarus.dropwizard.guice.test.client.builder.util.TestRequestConfigPrinter;
import ru.vyarus.dropwizard.guice.test.client.builder.util.conf.JerseyRequestConfigurer;
import ru.vyarus.dropwizard.guice.test.client.util.SourceAwareValue;
import java.text.DateFormat;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/**
 * Request configuration. Used to configure client defaults and for exact request configuration.
 * The main problem with the jersey client api is that it split into two phases: request target (including
 * query params) and request itself. So we have to collect all required data separately to apply both phases
 * at once (to provide simpler api).
 * <p>
 * The configuration is hierarchical: sub-clients could inherit top level configurations (defaults copies on
 * creation).
 * <p>
 * Most properties provide {@link Supplier}-based configuration variant for lazy evaluation (applicable for defaults,
 * when actual value is resolved in time of request creation and not in time of default registration).
 * <p>
 * Also provides direct access for {@link jakarta.ws.rs.client.WebTarget} and
 * {@link jakarta.ws.rs.client.Invocation.Builder} objects with {@link #configurePath(java.util.function.Function)} and
 * {@link #configureRequest(java.util.function.Consumer)} methods. Config itself is registered in these methods
 * to apply all collected data.
 * <p>
 * Object also keeps data formatters to be used in form builder.
 *
 * @author Vyacheslav Rusakov
 * @since 13.09.2025
 */
@SuppressWarnings({ "PMD.GodClass", "PMD.TooManyMethods", "PMD.ExcessivePublicCount", "PMD.CouplingBetweenObjects", "PMD.CyclomaticComplexity", "checkstyle:OverloadMethodsDeclarationOrder" })
public class TestRequestConfig implements Function<WebTarget, WebTarget>, Consumer<Invocation.Builder> {

    // suppliers used for "defaults" case
    private final Map<String, SourceAwareValue<Object>> queryParams = new LinkedHashMap<>();

    private final Map<String, SourceAwareValue<Object>> matrixParams = new LinkedHashMap<>();

    private final Map<String, SourceAwareValue<Object>> pathParams = new LinkedHashMap<>();

    private final Map<String, SourceAwareValue<Object>> headers = new LinkedHashMap<>();

    private final Map<String, SourceAwareValue<Cookie>> cookies = new LinkedHashMap<>();

    private final Map<String, SourceAwareValue<Object>> properties = new LinkedHashMap<>();

    // jersey extensions registration (normally registered with .register())
    private final Map<Class<?>, SourceAwareValue<?>> extensions = new LinkedHashMap<>();

    private final List<SourceAwareValue<Function<WebTarget, WebTarget>>> pathModifiers = new ArrayList<>();

    private final List<SourceAwareValue<Consumer<Invocation.Builder>>> requestModifiers = new ArrayList<>();

    private SourceAwareValue<String[]> acceptHeader;

    private SourceAwareValue<String[]> languageHeader;

    private SourceAwareValue<String[]> encondingHeader;

    private SourceAwareValue<CacheControl> cache;

    // used for form fields serialization
    private SourceAwareValue<DateFormat> dateFormatter;

    private SourceAwareValue<DateTimeFormatter> dateTimeFormatter;

    private boolean debugEnabled;

    private Consumer<RequestTracker> requestAssertion;

    /**
     * Create a request config.
     *
     * @param base base configuration (optional) to copy values from
     */
    @SuppressWarnings("PMD.ConstructorCallsOverridableMethod")
    public TestRequestConfig(@Nullable final TestRequestConfig base) {
        configurePath(this);
        configureRequest(this);
        if (base != null) {
            copy(base);
        }
    }

    /**
     * Provides direct access for jersey {@link jakarta.ws.rs.client.WebTarget} object configuration.
     *
     * @param modifier function, applying request target configuration
     * @return builder instance for chained calls
     */
    public TestRequestConfig configurePath(final Function<WebTarget, WebTarget> modifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Provides direct access for jersey {@link jakarta.ws.rs.client.Invocation.Builder} object configuration.
     *
     * @param modifier consumer, applying request configuration
     * @return builder instance for chained calls
     */
    public TestRequestConfig configureRequest(final Consumer<Invocation.Builder> modifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Jersey client property configuration ({@link org.glassfish.jersey.client.JerseyClient#property(String, Object)}).
     * <p>
     * Multiple calls override previous value.
     *
     * @param name  property name
     * @param value property value
     * @return builder instance for chained calls
     * @see org.glassfish.jersey.client.ClientProperties
     */
    public TestRequestConfig property(final String name, final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configure jersey client property configuration
     * ({@link org.glassfish.jersey.client.JerseyClient#property(String, Object)}).
     * <p>
     * Multiple calls override previous value.
     *
     * @param name     property name
     * @param supplier value supplier
     * @return builder instance for chained calls
     * @see org.glassfish.jersey.client.ClientProperties
     */
    public TestRequestConfig property(final String name, final Supplier<Object> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configure jersey client extension registration
     * ({@link org.glassfish.jersey.client.JerseyClient#register(Class)}).
     * Could be useful, for example, to register custom {@link jakarta.ws.rs.ext.MessageBodyReader}.
     * <p>
     * Multiple registrations of the same class will be ignored (extensions tracked by type).
     *
     * @param type extension class
     * @param <K>  extension type
     * @return builder instance for chained calls
     */
    @SuppressWarnings("unchecked")
    public <K> TestRequestConfig register(final Class<K> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configure jersey client extension registration
     * ({@link org.glassfish.jersey.client.JerseyClient#register(Object)}).
     * Could be useful, for example, to register custom {@link jakarta.ws.rs.ext.MessageBodyReader} (as instance).
     * <p>
     * When called with different instances of the same class: only the latest registration will be used
     * (extensions tracked by type).
     *
     * @param extension extensions instance
     * @param <K>       extension type
     * @return builder instance for chained calls
     */
    @SuppressWarnings("unchecked")
    public <K> TestRequestConfig register(final K extension) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configure jersey client extension registration
     * ({@link org.glassfish.jersey.client.JerseyClient#register(Object)}).
     * Supplier could return either class or extension instance.
     * <p>
     * When called with different instances of the same class: only the latest registration will be used
     * (extensions tracked by type).
     *
     * @param type     extension type
     * @param supplier extension instance or null (for class)
     * @param <K>      extension type
     * @return builder instance for chained calls
     */
    public <K> TestRequestConfig register(final Class<K> type, @Nullable final Supplier<K> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configure request Accept header ({@link jakarta.ws.rs.client.Invocation.Builder#accept(String...)}).
     * <p>
     * Multiple calls override previous value.
     *
     * @param accept media types required for response
     * @return builder instance for chained calls
     * @see jakarta.ws.rs.core.MediaType
     */
    public TestRequestConfig accept(final String... accept) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configure request Accept-Language header
     * ({@link jakarta.ws.rs.client.Invocation.Builder#acceptLanguage(String...)}).
     * <p>
     * Multiple calls override previous value.
     *
     * @param language languages to accept
     * @return builder instance for chained calls
     */
    public TestRequestConfig acceptLanguage(final String... language) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configure request Accept-Encoding header
     * ({@link jakarta.ws.rs.client.Invocation.Builder#acceptEncoding(String...)}).
     * <p>
     * Multiple calls override previous value.
     *
     * @param encoding encodings to accept
     * @return builder instance for chained calls
     */
    public TestRequestConfig acceptEncoding(final String... encoding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configure request Cache-Control header
     * ({@link jakarta.ws.rs.client.Invocation.Builder#cacheControl(CacheControl)}).
     * <p>
     * Multiple calls override previous value.
     *
     * @param cacheControl cache control header value (as string).
     * @return builder instance for chained calls
     */
    public TestRequestConfig cacheControl(final String cacheControl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configure request Cache-Control header
     * ({@link jakarta.ws.rs.client.Invocation.Builder#cacheControl(CacheControl)}).
     * <p>
     * Multiple calls override previous value.
     *
     * @param cacheControl cache control settings to apply to request.
     * @return builder instance for chained calls
     */
    public TestRequestConfig cacheControl(final CacheControl cacheControl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configure request query parameter ({@link jakarta.ws.rs.client.WebTarget#queryParam(String, Object...)}).
     * <p>
     * Note: jersey api supports multiple query parameters with the same name (in this case multiple parameters
     * added). The same result could be achieved by passing list or array into this api.
     * <p>
     * Multiple calls with the same name override the previous value (the only way to specify multiple values is
     * using list or array as value).
     *
     * @param name  query parameter name
     * @param value parameter value (list or array for multiple values)
     * @return builder instance for chained calls
     */
    public TestRequestConfig queryParam(final String name, final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configure request query parameter ({@link jakarta.ws.rs.client.WebTarget#queryParam(String, Object...)}).
     * <p>
     * Note: jersey api supports multiple query parameters with the same name (in this case multiple parameters
     * added). The same result could be achieved by passing list or array into this api.
     * <p>
     * Multiple calls with the same name override the previous value (the only way to specify multiple values is
     * using list or array as value).
     *
     * @param name     param name
     * @param supplier value supplier (list or array for multiple values)
     * @return builder instance for chained calls
     */
    public TestRequestConfig queryParam(final String name, final Supplier<Object> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configure request path parameter
     * ({@link jakarta.ws.rs.client.WebTarget#resolveTemplateFromEncoded(String, Object)}).
     * <p>
     * Note: parameter value assumed to be encoded to be able to specify matrix parameters (in the middle of the path):
     * {@code pathParam("var", "/path;var=1;val=2")}.
     *
     * @param name  parameter name
     * @param value parameter value
     * @return builder instance for chained calls
     */
    public TestRequestConfig pathParam(final String name, final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configure request path parameter
     * ({@link jakarta.ws.rs.client.WebTarget#resolveTemplateFromEncoded(String, Object)}).
     *
     * @param name     parameter name
     * @param supplier parameter value supplier
     * @return builder instance for chained calls
     */
    public TestRequestConfig pathParam(final String name, final Supplier<Object> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configure request matrix parameter ({@link jakarta.ws.rs.client.WebTarget#matrixParam(String, Object...)}).
     * <p>
     * Note: jersey api supports multiple matrix parameters with the same name (in this case multiple parameters
     * added). The same result could be achieved by passing list or array into this api.
     * <p>
     * Multiple calls with the same name override the previous value (the only way to specify multiple values is
     * using list or array as value).
     *
     * @param name  matrix parameter name
     * @param value parameter value (list or array for multiple values)
     * @return builder instance for chained calls
     */
    public TestRequestConfig matrixParam(final String name, final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configure request matrix parameter ({@link jakarta.ws.rs.client.WebTarget#matrixParam(String, Object...)}).
     * <p>
     * Note: jersey api supports multiple matrix parameters with the same name (in this case multiple parameters
     * added). The same result could be achieved by passing list or array into this api.
     * <p>
     * Multiple calls with the same name override the previous value (the only way to specify multiple values is
     * using list or array as value).
     *
     * @param name     param name
     * @param supplier value supplier (list or array for multiple values)
     * @return builder instance for chained calls
     */
    public TestRequestConfig matrixParam(final String name, final Supplier<Object> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configure request header ({@link jakarta.ws.rs.client.Invocation.Builder#header(String, Object)}).
     * <p>
     * Multiple calls override previous value.
     *
     * @param name  header name
     * @param value header value
     * @return builder instance for chained calls
     */
    public TestRequestConfig header(final String name, final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configure request header ({@link jakarta.ws.rs.client.Invocation.Builder#header(String, Object)}).
     * <p>
     * Multiple calls override previous value.
     *
     * @param name     header name
     * @param supplier value supplier
     * @return builder instance for chained calls
     */
    public TestRequestConfig header(final String name, final Supplier<Object> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configure request cookie ({@link jakarta.ws.rs.client.Invocation.Builder#cookie(jakarta.ws.rs.core.Cookie)}.
     * <p>
     * Use cookie builder: {@code new NewCookie.Builder(name).value(value).build()}.
     * <p>
     * Multiple calls override previous value.
     *
     * @param cookie cookie value
     * @return builder instance for chained calls
     * @see jakarta.ws.rs.core.NewCookie
     */
    public TestRequestConfig cookie(final Cookie cookie) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configure request cookie ({@link jakarta.ws.rs.client.Invocation.Builder#cookie(jakarta.ws.rs.core.Cookie)}.
     * <p>
     * Multiple calls override previous value.
     *
     * @param name     name
     * @param supplier value suppler
     * @return builder instance for chained calls
     * @see jakarta.ws.rs.core.NewCookie
     */
    public TestRequestConfig cookie(final String name, final Supplier<Cookie> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configure java.util date formatter for form fields (used in
     * {@link ru.vyarus.dropwizard.guice.test.client.builder.FormBuilder}).
     *
     * @param formatter date formatter
     * @return builder instance for chained calls
     */
    public TestRequestConfig formDateFormatter(final DateFormat formatter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configure java.time formatter for form fields (used in
     * {@link ru.vyarus.dropwizard.guice.test.client.builder.FormBuilder}).
     *
     * @param formatter date formatter
     * @return builder instance for chained calls
     */
    public TestRequestConfig formDateTimeFormatter(final DateTimeFormatter formatter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enable debug output for configured requests.
     *
     * @param debug true to enable debug, false to disable
     * @return builder instance for chained calls
     */
    public TestRequestConfig debug(final boolean debug) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert configuration applied to {@link jakarta.ws.rs.client.WebTarget} and
     * {@link jakarta.ws.rs.client.Invocation.Builder}.
     * <p>
     * Option implicitly enables debug.
     * <p>
     * Assertions would be executed just before request execution
     *
     * @param assertion assertions
     * @return builder instance for chained calls
     */
    public TestRequestConfig assertRequest(final Consumer<RequestTracker> assertion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build jersey client request with configured values.
     *
     * @param webTarget target
     * @return pre-configured jersey client request builder
     */
    @SuppressWarnings("PMD.SystemPrintln")
    public Invocation.Builder applyRequestConfiguration(final WebTarget webTarget) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Clear configuration.
     *
     * @return builder instance for chained calls
     */
    public TestRequestConfig clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true if any configuration applied, false otherwise
     */
    @SuppressWarnings({ "checkstyle:CyclomaticComplexity", "checkstyle:BooleanExpressionComplexity" })
    public boolean hasConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return render configured values as string
     */
    public String printConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured query parameter names or empty set if not configured
     */
    public Set<String> getConfiguredQueryParams() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured query parameters map or empty map if not configured
     */
    public Map<String, Object> getConfiguredQueryParamsMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return query parameters with declaration sources or empty map if not configured
     */
    public Map<String, SourceAwareValue<Object>> getConfiguredQueryParamsSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured matrix parameter names or empty set if not configured
     */
    public Set<String> getConfiguredMatrixParams() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured matrix parameters map or empty map if not configured
     */
    public Map<String, Object> getConfiguredMatrixParamsMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return matrix parameters with declaration sources or empty map if not configured
     */
    public Map<String, SourceAwareValue<Object>> getConfiguredMatrixParamsSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured header names or empty set if not configured
     */
    public Set<String> getConfiguredHeaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured headers map or empty map if not configured
     */
    public Map<String, Object> getConfiguredHeadersMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured headers with declaration sources or empty map if not configured
     */
    public Map<String, SourceAwareValue<Object>> getConfiguredHeadersSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured cookie names or empty set if not configured
     */
    public Set<String> getConfiguredCookies() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured cookies map or empty map if not configured
     */
    public Map<String, Cookie> getConfiguredCookiesMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured cookie with declaration sources or empty map if not configured
     */
    public Map<String, SourceAwareValue<Cookie>> getConfiguredCookiesSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured property names or empty set if not configured
     */
    public Set<String> getConfiguredProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured properties map or empty map if not configured
     */
    public Map<String, Object> getConfiguredPropertiesMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured properties with declaration sources or empty map if not configured.
     */
    public Map<String, SourceAwareValue<Object>> getConfiguredPropertiesSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured extension classes or empty set if not configured.
     */
    public Set<Class<?>> getConfiguredExtensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Note: extensions registered with class will have class in value.
     *
     * @return configured extensions map or empty map if not configured
     */
    public Map<Class<?>, Object> getConfiguredExtensionsMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured extensions with declaration sources or empty map if not configured
     */
    public Map<Class<?>, SourceAwareValue<?>> getConfiguredExtensionsSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured path param names or empty set if not configured
     */
    public Set<String> getConfiguredPathParams() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured path params map or empty map if not configured
     */
    public Map<String, Object> getConfiguredPathParamsMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured path params with declaration sources or empty map if not configured
     */
    public Map<String, SourceAwareValue<Object>> getConfiguredPathParamsSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured accept media types or empty list if not configured
     */
    public List<String> getConfiguredAccepts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured media types with declaration source or null if not configured
     */
    @Nullable
    public SourceAwareValue<String[]> getConfiguredAcceptsSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured languages or empty list if not configured
     */
    public List<String> getConfiguredLanguages() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured languages with declaration source or null if not configured
     */
    @Nullable
    public SourceAwareValue<String[]> getConfiguredLanguagesSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured accept languages or empty list if not configured
     */
    public List<String> getConfiguredEncodings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured encodings with declaration source or null if not configured
     */
    @Nullable
    public SourceAwareValue<String[]> getConfiguredEncodingsSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured java.util date formatter or null if not configured
     */
    @Nullable
    public DateFormat getConfiguredFormDateFormatter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured java.util date formatter supplier with declaration source or null if not configured
     */
    @Nullable
    public SourceAwareValue<DateFormat> getConfiguredFormDateFormatterSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured java.time date formatter or null if not configured
     */
    @Nullable
    public DateTimeFormatter getConfiguredFormDateTimeFormatter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured java.time date formatter supplier with declaration source or null if not configured
     */
    @Nullable
    public SourceAwareValue<DateTimeFormatter> getConfiguredFormDateTimeFormatterSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured cache control or null if not configured
     */
    @Nullable
    public CacheControl getConfiguredCacheControl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured cache control with declaration source or null
     */
    @Nullable
    public SourceAwareValue<CacheControl> getConfiguredCacheControlSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return custom path modifiers (excluding config object itself)
     */
    public List<Function<WebTarget, WebTarget>> getConfiguredPathModifiers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured path modifiers with declaration sources or empty list
     */
    public List<? extends SourceAwareValue<Function<WebTarget, WebTarget>>> getConfiguredPathModifiersSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return custom request modifiers (excluding config object itself)
     */
    public List<Consumer<Invocation.Builder>> getConfiguredRequestModifiers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured request modifiers with declaration sources or empty list
     */
    public List<? extends SourceAwareValue<Consumer<Invocation.Builder>>> getConfiguredRequestModifiersSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true if debug enabled
     */
    public boolean isDebugEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Applies target configuration. Used under {@link #configurePath(java.util.function.Function)}.
     * <p>
     * Implicitly called by {@link #applyRequestConfiguration(jakarta.ws.rs.client.WebTarget)}.
     *
     * @param webTarget target to configure
     * @return configured target
     */
    @Override
    public WebTarget apply(final WebTarget webTarget) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Applies builder configurations. Used under {@link #configureRequest(java.util.function.Consumer)}.
     * <p>
     * Implicitly called by {@link #applyRequestConfiguration(jakarta.ws.rs.client.WebTarget)}.
     *
     * @param request builder to configure.
     */
    @Override
    public void accept(final Invocation.Builder request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void copy(final TestRequestConfig base) {
        queryParams.putAll(base.queryParams);
        matrixParams.putAll(base.matrixParams);
        pathParams.putAll(base.pathParams);
        headers.putAll(base.headers);
        cookies.putAll(base.cookies);
        properties.putAll(base.properties);
        extensions.putAll(base.extensions);
        acceptHeader = base.acceptHeader;
        languageHeader = base.languageHeader;
        encondingHeader = base.encondingHeader;
        if (base.pathModifiers.size() > 1) {
            pathModifiers.addAll(base.pathModifiers.subList(1, base.pathModifiers.size()));
        }
        if (base.requestModifiers.size() > 1) {
            requestModifiers.addAll(base.requestModifiers.subList(1, base.requestModifiers.size()));
        }
        dateFormatter = base.dateFormatter;
        dateTimeFormatter = base.dateTimeFormatter;
        cache = base.cache;
        debugEnabled = base.debugEnabled;
        requestAssertion = base.requestAssertion;
    }

    private <T> SourceAwareValue<T> value(final Supplier<T> supplier) {
        return new SourceAwareValue<>(supplier, RequestModifierSource.getSource());
    }
}
