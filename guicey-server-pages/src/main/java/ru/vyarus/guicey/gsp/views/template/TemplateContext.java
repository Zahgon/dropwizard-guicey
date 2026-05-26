package ru.vyarus.guicey.gsp.views.template;

import com.google.common.base.CharMatcher;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import io.dropwizard.views.common.ViewRenderer;
import org.glassfish.jersey.server.internal.process.MappableException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.vyarus.dropwizard.guice.module.installer.util.PathUtils;
import ru.vyarus.guicey.gsp.app.asset.AssetLookup;
import ru.vyarus.guicey.gsp.app.filter.redirect.ErrorRedirect;
import ru.vyarus.guicey.gsp.app.filter.redirect.TemplateRedirect;
import ru.vyarus.guicey.gsp.app.util.ResourceLookup;
import jakarta.annotation.Nullable;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.ws.rs.WebApplicationException;
import java.net.URL;

/**
 * Contains context information for rendered template. The most useful information is original request path:
 * each template rendering request is redirected into resource (rest) and so it's impossible to know
 * original path from the request object (inside rest resource).
 * <p>
 * Template context object is thread-bound and available during template rendering request processing.
 *
 * @author Vyacheslav Rusakov
 * @since 25.10.2018
 */
public class TemplateContext {

    private final Logger logger = LoggerFactory.getLogger(TemplateContext.class);

    /**
     * Application name.
     */
    private final String appName;

    /**
     * Root url.
     */
    private final String rootUrl;

    /**
     * Rest may be mapped to sub url: it is very important to know the current sub url because, without it, it would
     * be impossible to properly resolve template (because we have only part of path and cant match extended asset
     * locations). For root matching, context will be empty
     */
    private final String restSubContext;

    /**
     * It's important to know the current assumed rest prefix to properly compute path in direct template resource
     * because resource itself may be registered on any level (due to sub mappings or different application).
     */
    private final String restPrefix;

    /**
     * Called when path looks like direct template call.
     */
    private final ViewRenderer directTemplateRenderer;

    /**
     * Asset lookup.
     */
    private final AssetLookup assets;

    /**
     * Error redirector.
     */
    private final ErrorRedirect errorRedirect;

    /**
     * Context requirest.
     */
    private final HttpServletRequest request;

    /**
     * Context response.
     */
    private final HttpServletResponse response;

    /**
     * Resource class.
     */
    private Class resourceClass;

    /**
     * Template, declared in annotation.
     */
    private String annotationTemplate;

    /**
     * Disable auto errors handling.
     */
    private boolean manualErrorHandling;

    /**
     * Create template context.
     *
     * @param appName                application name
     * @param rootUrl                root url
     * @param restSubContext         rest sub context
     * @param restPrefix             rest prefix
     * @param directTemplateRenderer template renderer
     * @param assets                 assets lookup
     * @param errorRedirect          error redirect
     * @param request                request object
     * @param response               response object
     */
    @SuppressWarnings("checkstyle:ParameterNumber")
    public TemplateContext(final String appName, final String rootUrl, final String restSubContext, final String restPrefix, final ViewRenderer directTemplateRenderer, final AssetLookup assets, final ErrorRedirect errorRedirect, final HttpServletRequest request, final HttpServletResponse response) {
        this.appName = appName;
        this.rootUrl = rootUrl;
        this.restSubContext = restSubContext;
        this.restPrefix = restPrefix;
        this.directTemplateRenderer = directTemplateRenderer;
        this.assets = assets;
        this.errorRedirect = errorRedirect;
        this.request = request;
        this.response = response;
    }

    /**
     * @return thread bound template context instance
     */
    public static TemplateContext getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return server pages application name
     */
    public String getAppName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return root url for server pages application
     */
    public String getRootUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Different rest prefix may be mapped to sub context (e.g. /sub/ -&gt; com.foo.app/). If such sub context
     * detected (during rest redirection) then original url miss such sub context. In order to properly resolve
     * templates (assets may also be mapped to sub context) original path is required.
     *
     * @return current sub context mapping (after rest view, mapped to sub context, redirection) or empty string
     * if no sub context
     */
    public String getRestSubContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Context rest mapping path. Important for direct template resource to properly identify target path
     * because direct template resource may appear on any level (due to sub mappings or mapping in other applications).
     *
     * @return rest prefix used under current template call
     */
    public String getRestPrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * True means that one of registered view renderers recognize path as template file. In real life, such
     * path may be handled with special rest mapping instead, so this flag is useful only for cases when
     * no matching rest found for path (because, without it, it would be impossible to differentiate template not found
     * and rest path not matched cases).
     *
     * @return true if current path could be direct template call
     */
    public boolean isDirectTemplate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * View renderer used for direct templates render (which can't be done with default dropwizard view mechanism
     * due to the need of correct exception handling).
     *
     * @return view renderer, recognized template
     */
    public ViewRenderer getDirectTemplateRenderer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Each template render is redirected to rest resource so it's impossible to obtain original uri from request
     * object inside the resource.
     *
     * @return original call url
     */
    public String getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Method may be used to access original request object (in edge cases).
     *
     * @return original request object (before any redirection)
     * @see #getUrl() for original request URI
     * @see #getRootUrl() for root mapping url
     */
    public HttpServletRequest getRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Raw response is required for redirection logic to avoid response processing loops
     * due to hk wrappers (if hk injection were used for response object injection it would always be a proxy).
     * <p>
     * Method may be used to handle response directly (in edge cases)
     *
     * @return original response object
     */
    public HttpServletResponse getResponse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set resource class to check template relative to class.
     * Used by {@link ru.vyarus.guicey.gsp.app.rest.support.TemplateAnnotationFilter}.
     *
     * @param base resource class
     */
    public void setResourceClass(final Class base) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Used by {@link ru.vyarus.guicey.gsp.app.rest.support.TemplateAnnotationFilter} to set template file
     * declared in {@link Template} annotation on rest resource.
     *
     * @param template template file path
     */
    public void setAnnotationTemplate(final String template) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Disables GSP error pages support. Activated by presence of {@link ManualErrorHandling} annotation on resource
     * method or resource itself. Used by {@link ru.vyarus.guicey.gsp.app.rest.support.TemplateAnnotationFilter}.
     * <p>
     * May be set manually, but it is not recommended - prefer annotations usage to clearly declare "exceptions" from
     * global errors handling.
     *
     * @param manualErrors true to disable GSP errors handling, false to activate GSP error pages
     */
    public void setManualErrorHandling(final boolean manualErrors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Lookup relative template path either relative to resource class (if annotated with {@link Template} or
     * in one of pre-configured classpath locations. If passed template is null it will be
     * taken from {@link Template} annotation from resource class.
     * <p>
     * When provided template path is absolute - it is searched by direct location only.
     *
     * @param template template path or null
     * @return absolute path to template
     * @throws NullPointerException      if template path not set
     * @throws TemplateNotFoundException if template not found
     */
    public String lookupTemplatePath(@Nullable final String template) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Load asset from one of registered locations.
     * <p>
     * Method assumes to load absolute classpath location (through all custom class loaders, if registered).
     * But, if direct lookup fails, it will perform relative resolution (search in all registered
     * locations).
     * <p>
     * If custom class loaders used for assets declarations then template engines must be customized to resolve
     * templates through this method (otherwise they would not be able to find it in custom class loader).
     * For freemarker integration already provided and could be activated with
     * {@link ru.vyarus.guicey.gsp.ServerPagesBundle.ViewsBuilder#enableFreemarkerCustomClassLoadersSupport()}.
     *
     * @param path absolute or relative path
     * @return resource url or null if not found
     */
    public URL loadAsset(final String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Perform redirection to error page (if registered) or handle SPA route (if 404 response and SPA support enabled).
     * <p>
     * When only resulted status code is known use {@code WebApplicationException(code)} as argument for redirection.
     * <p>
     * It is safe to call redirection multiple times: only first call will be actually handled (assuming next errors
     * appear during error page rendering and can't be handled).
     * <p>
     * Method is not intended to be used directly, but could be in specific (maybe complex) edge cases.
     *
     * @param ex exception instance
     * @return true if redirect performed, false if no redirect performed
     */
    public boolean redirectError(final Throwable ex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private WebApplicationException wrap(final Throwable exception) {
        Throwable cause = exception;
        // compensate MappableException
        while (cause instanceof MappableException) {
            cause = cause.getCause();
        }
        return cause instanceof WebApplicationException ? (WebApplicationException) cause : new WebApplicationException(cause, 500);
    }
}
