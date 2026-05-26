package ru.vyarus.guicey.gsp.info.model;

import com.google.common.collect.Multimap;
import ru.vyarus.guicey.gsp.app.filter.redirect.ErrorRedirect;
import ru.vyarus.guicey.gsp.app.rest.log.HiddenViewPath;
import ru.vyarus.guicey.gsp.app.rest.log.MappedViewPath;
import java.util.List;
import java.util.Map;

/**
 * Information model for registered gsp application.
 *
 * @author Vyacheslav Rusakov
 * @since 03.12.2019
 */
@SuppressWarnings("PMD.TooManyFields")
public class GspApp {

    private String name;

    private boolean mainContext;

    // mapping url relative to context
    private String mappingUrl;

    // mapping url relative to server root (including context mapping path)
    private String rootUrl;

    private List<String> requiredRenderers;

    private String mainAssetsLocation;

    // relative path (sub/) --> package mappings (com/foo/bar/)
    // "" --> root mappings
    private Multimap<String, String> assets;

    // relative path (sub/) --> rest mapping prefix (some/prefix/)
    // "" --> main application rest prefix
    private Map<String, String> views;

    private Multimap<String, String> assetExtensions;

    private Map<String, String> viewExtensions;

    private String restRootUrl;

    private String indexFile;

    private String filesRegex;

    private boolean hasDefaultFilesRegex;

    private boolean spa;

    private String spaRegex;

    private boolean hasDefaultSpaRegex;

    private Map<Integer, String> errorPages;

    private List<MappedViewPath> viewPaths;

    private List<HiddenViewPath> hiddenViewPaths;

    /**
     * @return application name
     */
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param name application name
     */
    public void setName(final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true for main context, false for admin
     */
    public boolean isMainContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param mainContext true to identify main context, false for admin context
     */
    public void setMainContext(final boolean mainContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return application mapping url (relative to context)
     */
    public String getMappingUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param mappingUrl application mapping url
     */
    public void setMappingUrl(final String mappingUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return application mapping url prefixed with context (full url relative to server root)
     */
    public String getRootUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param rootUrl application mapping url prefixed with context
     */
    public void setRootUrl(final String rootUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return list of required renderers or empty list
     */
    public List<String> getRequiredRenderers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param requiredRenderers list of required renderers
     */
    public void setRequiredRenderers(final List<String> requiredRenderers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Never starts with slash and always ends with slash.
     *
     * @return main assets classpath location
     */
    public String getMainAssetsLocation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param mainAssetsLocation main assets location
     */
    public void setMainAssetsLocation(final String mainAssetsLocation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returned assets are sorted for resolution: registration order of packages is preserved in order to be able
     * to override resources from previous registrations. In returned model registration order is reversed,
     * so the latest registered package will be the first (simply to check it first - correctly handle overrides).
     * <p>
     * Contexts never starts with slash, but always ends (for proper matching). Root context is empty string.
     * Classpath locations never starts with slash and always ends with slash.
     *
     * @return all application asset mappings (including extensions)
     */
    public Multimap<String, String> getAssets() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param assets application asset mappings
     */
    public void setAssets(final Multimap<String, String> assets) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * When root mapping is not explicitly declared, its set to application name (so map will never be empty).
     * <p>
     * Contexts never starts with slash, but always ends (for proper matching). Root context is empty string.
     * Rest prefixes never starts with slash and always ends with slash (for proper matching).
     *
     * @return all application view mappings (including extensions)
     */
    public Map<String, String> getViews() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param views all application view mappings
     */
    public void setViews(final Map<String, String> views) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return main rest mapping prefix
     */
    public String getMainRestPrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return only extension asset declarations or empty map
     */
    public Multimap<String, String> getAssetExtensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param assetExtensions additional assets locations
     */
    public void setAssetExtensions(final Multimap<String, String> assetExtensions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return only extension view rest mappings or empty map
     */
    public Map<String, String> getViewExtensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param viewExtensions extension view rest mappings
     */
    public void setViewExtensions(final Map<String, String> viewExtensions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * May be used to construct full rest urls (relative to server root).
     *
     * @return rest context mapping url or null when jetty not yet started
     */
    public String getRestRootUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param restRootUrl rest context mapping url
     */
    public void setRestRootUrl(final String restRootUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return configured index file (empty string by default, meaning index.html)
     */
    public String getIndexFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param indexFile index file
     */
    public void setIndexFile(final String indexFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return asset (static resources) calls detection regexp
     */
    public String getFilesRegex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param filesRegex asset detection regexp
     */
    public void setFilesRegex(final String filesRegex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true when default assets detection regexp used, false otherwise
     */
    public boolean isHasDefaultFilesRegex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param hasDefaultFilesRegex true when default assets detection regexp used
     */
    public void setHasDefaultFilesRegex(final boolean hasDefaultFilesRegex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true when spa routing enabled (serve index page for all requested paths, except assets), false
     * when disabled (default)
     */
    public boolean isSpa() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param spa true to identify SPA application
     */
    public void setSpa(final boolean spa) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return non spa route path recognition regexp
     */
    public String getSpaRegex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param spaRegex non spa route path recognition regexp
     */
    public void setSpaRegex(final String spaRegex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true when default regexp used, false otherwise
     */
    public boolean isHasDefaultSpaRegex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param hasDefaultSpaRegex true when default regexp used
     */
    public void setHasDefaultSpaRegex(final boolean hasDefaultSpaRegex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Default error page has -1 code.
     *
     * @return configured error pages (mapping by code) or empty map if nothing configured
     */
    public Map<Integer, String> getErrorPages() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param errorPages error pages
     */
    public void setErrorPages(final Map<Integer, String> errorPages) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return default error page (for all non mapped error codes) or null if not declared
     */
    public String getDefaultErrorPage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return mapped view rest methods
     */
    public List<MappedViewPath> getViewPaths() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param viewPaths mapped view rest methods
     */
    public void setViewPaths(final List<MappedViewPath> viewPaths) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Hidden methods appear when sub url mapped to different rest prefix, making all root rest paths under the
     * same prefix unreachable.
     *
     * @return hidden view rest method
     */
    public List<HiddenViewPath> getHiddenViewPaths() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param hiddenViewPaths hidden view path
     */
    public void setHiddenViewPaths(final List<HiddenViewPath> hiddenViewPaths) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
