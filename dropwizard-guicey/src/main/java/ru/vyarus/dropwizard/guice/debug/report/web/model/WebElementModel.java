package ru.vyarus.dropwizard.guice.debug.report.web.model;

import com.google.inject.Key;
import com.google.inject.servlet.UriPatternType;

/**
 * ServletModule servlet or filter registration model.
 *
 * @author Vyacheslav Rusakov
 * @since 23.10.2019
 */
public class WebElementModel {

    private final WebElementType type;

    private final Key key;

    private final boolean instance;

    private String pattern;

    private UriPatternType patternType;

    /**
     * Create model.
     *
     * @param type     element type
     * @param key      binding key
     * @param instance true for instance
     */
    public WebElementModel(final WebElementType type, final Key key, final boolean instance) {
        this.type = type;
        this.key = key;
        this.instance = instance;
    }

    /**
     * @param pattern binding pattern
     */
    public void setPattern(final String pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param patternType binding pattern type
     */
    public void setPatternType(final UriPatternType patternType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return element type
     */
    public WebElementType getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return binding pattern
     */
    public String getPattern() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return binding pattern type
     */
    public UriPatternType getPatternType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return binding key
     */
    public Key getKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true for binding by instance
     */
    public boolean isInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
