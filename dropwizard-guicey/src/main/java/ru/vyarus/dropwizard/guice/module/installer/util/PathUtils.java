package ru.vyarus.dropwizard.guice.module.installer.util;

import com.google.common.base.CharMatcher;
import com.google.common.base.Joiner;
import com.google.common.base.Strings;
import java.util.regex.Pattern;

/**
 * Path and URL utils. Cover common cases when path must be cleaned (remove duplicate slashes and round backslashes),
 * trim leading/trailing slashes etc.
 *
 * @author Vyacheslav Rusakov
 * @since 06.12.2018
 */
public final class PathUtils {

    /**
     * Slash.
     */
    public static final String SLASH = "/";

    private static final Pattern PATH_DIRTY_SLASHES = Pattern.compile("(?<!:)\\s*/\\s*(/+\\s*)?");

    private static final CharMatcher TRIM_SLASH = CharMatcher.is('/');

    private static final CharMatcher TRIM_STAR = CharMatcher.is('*');

    private PathUtils() {
    }

    /**
     * Combine parts into correct path avoiding duplicate slashes and replacing backward slashes. Null and empty
     * parts are ignored. No leading or trailing slash appended.
     * <p>
     * May contain base url as first part, e.g. "http://localhost/" and double slash there would not be replaced.
     *
     * @param parts path parts
     * @return combined path from supplied parts
     */
    public static String path(final String... parts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Cleanup duplicate slashes and replace backward slashes.
     *
     * @param path path to cleanup
     * @return path with canonical slashes
     */
    public static String normalize(final String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param path path
     * @return path started with slash (original path if it already starts with slash)
     */
    public static String leadingSlash(final String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Exception: slash is not applied to empty string because in this case it would become leading slash too
     * (may not be desired behaviour).
     *
     * @param path path
     * @return path ended with slash (original path if it already ends with slash)
     */
    public static String trailingSlash(final String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Method used to cleanup wildcard paths like "/*" into "/".
     *
     * @param path path
     * @return path without leading / trailing stars
     */
    public static String trimStars(final String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Note: assumed that leading and trailing slashed are not backslashes (in this case use
     * {@link #normalize(String)} first).
     *
     * @param path path
     * @return path without leading / trailing slashes
     */
    public static String trimSlashes(final String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Note: assumed that leading slash is not backslash (in this case use
     * {@link #normalize(String)} first).
     *
     * @param path path
     * @return path without leading slash
     */
    public static String trimLeadingSlash(final String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Note: assumed that trailing slash is not backslash (in this case use
     * {@link #normalize(String)} first).
     *
     * @param path path
     * @return path without trailing slash
     */
    public static String trimTrailingSlash(final String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Method used to normalize and remove leading slash to convert path into relative if it starts from slash.
     * This is important for html pages with base tag declared: relative paths correctly resolved relative to
     * application root.
     *
     * @param path path to make relative
     * @return relative path (without leading slash)
     */
    public static String relativize(final String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returned location path does not contain leading slash because its not needed for direct classpath resource
     * loading.
     *
     * @param cls class
     * @return class location path
     */
    public static String packagePath(final Class cls) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Normalization for sub section (sub folder) url path. Rules:
     * <ul>
     *     <li>Backslashes replaced with '/'</li>
     *     <li>Url must not starts with '/'</li>
     *     <li>Url must end with '/' (to prevent false sub-string matches when path used for matches)</li>
     * </ul>
     * <p>
     * The difference with {@link #relativize(String)} is that trailing slash is applied (which is wrong for urls!).
     * <p>
     * IMPORTANT: '/' will become '' (here leading and trailing slash rules conflict, but leading rule wins as
     * more important in this case).
     *
     * @param path path
     * @return normalized url
     */
    public static String normalizeRelativePath(final String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Normalize path by removing duplicate slashes and replacing backslashes. Non-http paths will always start
     * with "/". Trailing slash is removed. Special cases are "/" and "" which will be returned as "/".
     * <p>
     * For example, "some/path" normalized to "/some/path" and "http://localhost/some/path" preserved as is
     * "http://localhost/some/path".
     * <p>
     * Method mainly assumed to be used to format rest paths. With the slash at the beginning and no slash at the end
     * makes them easy to concatenate.
     *
     * @param path path to normalize
     * @return normalized path
     */
    public static String normalizeAbsolutePath(final String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Normalization for classpath resource path. Rules:
     * <ul>
     *     <li>Path use '/' as separator</li>
     *     <li>Backslashes replaced with '/'</li>
     *     <li>Path must not start with '/'</li>
     *     <li>Path ends with '/'</li>
     * </ul>
     *
     * @param path classpath path (with '.' or '/')
     * @return normalized classpath path
     */
    public static String normalizeClasspathPath(final String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
