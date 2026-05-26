package ru.vyarus.dropwizard.guice.test.rest;

import java.util.ArrayList;
import java.util.List;

/**
 * Stub rest configuration for {@link RestStubsHook}.
 *
 * @author Vyacheslav Rusakov
 * @since 20.04.2025
 */
public class StubRestConfig {

    private final List<Class<?>> resources = new ArrayList<>();

    private final List<Class<?>> disableResources = new ArrayList<>();

    private final List<Class<?>> jerseyExtensions = new ArrayList<>();

    private boolean disableAllJerseyExtensions;

    private boolean disableDropwizardExceptionMappers;

    private final List<Class<?>> disableJerseyExtensions = new ArrayList<>();

    private boolean logRequests = true;

    private TestContainerPolicy container = TestContainerPolicy.DEFAULT;

    private boolean debug;

    /**
     * By default, all resources would be available. Use this option to run a subset of resources.
     *
     * @return resources to use in stub
     * @see #getDisableResources() to disable some default resources
     */
    public List<Class<?>> getResources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * NOTE: if resources specified in {@link #getResources()} then the disable option would be ignored (all required
     * resources already specified). This option is useful to exclude only some resources from the registered
     * application resources
     * <p>
     * Important: affects only resources, recognized as guicey extensions. Manually registered resources
     * would remain!
     *
     * @return resources to disable
     */
    public List<Class<?>> getDisableResources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * By default, all jersey extension, registered in application, would be registered. Use this option to specify
     * exact required extensions (all other application extensions would be disabled).
     * <p>
     * Important: this affects only guicey extensions (all other guicey extension would be simply disabled).
     * To disable core dropwizard exception mappers use {@link #setDisableDropwizardExceptionMappers(boolean)}.
     *
     * @return jersey extensions to use in stub
     */
    public List<Class<?>> getJerseyExtensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true to disable all application jersey extensions
     */
    public boolean isDisableAllJerseyExtensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * NOTE: if extensions specified in {@link #getJerseyExtensions()} then the disable option would be ignored (all
     * required extensions already specified).
     * <p>
     * Does not affect dropwizard default extensions (only affects extension, controlled by guicey).
     * Dropwizard exception mappers could be disabled with {@link #isDisableDropwizardExceptionMappers()}.
     *
     * @param disableAllJerseyExtensions true to disable all application jersey extensions
     */
    public void setDisableAllJerseyExtensions(final boolean disableAllJerseyExtensions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true dropwizard exception mappers
     */
    public boolean isDisableDropwizardExceptionMappers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * By default, all dropwizard exception mappers registered (same as in real application). For tests, it might be
     * more convenient to disable them and receive direct exception objects after test.
     *
     * @param disableDropwizardExceptionMappers true dropwizard exception mappers
     */
    public void setDisableDropwizardExceptionMappers(final boolean disableDropwizardExceptionMappers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * NOTE: if extensions specified in {@link #getJerseyExtensions()} then the disable option would be ignored (all
     * required extensions already specified). This option is useful to exclude only some extensions from the registered
     * application jersey extensions.
     * <p>
     * Does not affect dropwizard default extensions (only affects extension, controlled by guicey).
     * Dropwizard exception mappers could be disabled with {@link #isDisableDropwizardExceptionMappers()}.
     *
     * @return jersey extensions to disable
     */
    public List<Class<?>> getDisableJerseyExtensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true to print all requests and responses into console
     */
    public boolean isLogRequests() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Requests log enabled by default (like in {@link ru.vyarus.dropwizard.guice.test.ClientSupport}).
     *
     * @param logRequests true to print all requests and responses into console
     */
    public void setLogRequests(final boolean logRequests) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return required test container policy
     */
    public TestContainerPolicy getContainer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * By default, use a lightweight in-memory container, but switch to grizzly when it's available in classpath
     * (this is the default behavior of {@link org.glassfish.jersey.test.JerseyTest}).
     *
     * @param container required test container policy
     */
    public void setContainer(final TestContainerPolicy container) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true to enable client debug logs
     */
    public boolean isDebug() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enable client debug logs.
     *
     * @param debug true to enable debug logs
     */
    public void setDebug(final boolean debug) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
