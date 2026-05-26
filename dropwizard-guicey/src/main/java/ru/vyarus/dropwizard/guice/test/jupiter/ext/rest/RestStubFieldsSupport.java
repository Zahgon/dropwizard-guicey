package ru.vyarus.dropwizard.guice.test.jupiter.ext.rest;

import com.google.common.base.Preconditions;
import org.junit.jupiter.api.extension.ExtensionContext;
import ru.vyarus.dropwizard.guice.GuiceBundle;
import ru.vyarus.dropwizard.guice.debug.util.RenderUtils;
import ru.vyarus.dropwizard.guice.hook.GuiceyConfigurationHook;
import ru.vyarus.dropwizard.guice.module.GuiceyConfigurationInfo;
import ru.vyarus.dropwizard.guice.test.jupiter.TestGuiceyApp;
import ru.vyarus.dropwizard.guice.test.jupiter.env.TestExtension;
import ru.vyarus.dropwizard.guice.test.jupiter.env.field.AnnotatedField;
import ru.vyarus.dropwizard.guice.test.jupiter.env.field.AnnotatedTestFieldSetup;
import ru.vyarus.dropwizard.guice.test.jupiter.env.listen.EventContext;
import ru.vyarus.dropwizard.guice.test.rest.RestClient;
import ru.vyarus.dropwizard.guice.test.rest.RestStubsHook;
import ru.vyarus.dropwizard.guice.test.rest.StubRestConfig;
import ru.vyarus.dropwizard.guice.test.rest.support.ExtensionsSelector;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * {@link ru.vyarus.dropwizard.guice.test.jupiter.ext.rest.StubRest} field support implementation.
 * <p>
 * Only one annotated field is supported. Ready to use rest client injected as field value.
 * <p>
 * By default, all rest resources and jersey extensions registered in application are started. Dropwizard default
 * extensions are also registered - so "stub" completely reproduce application state.
 * <p>
 * As rest stub ignores web extensions (servlets, filters) then guicey disables all web extensions to avoid confusion
 * (by logged installed extensions).
 * <p>
 * Jersey container is started just after guicey bundle processing (and not in junit beforeAll) to support
 * guicey jersey report, which is reported just after application initialization (before beforeAll call).
 * <p>
 * AnnotatedTestFieldSetup used because of implemented Nested classes workflow (so nested class could see
 * a rest client declared in root).
 *
 * @author Vyacheslav Rusakov
 * @since 20.02.2025
 */
public class RestStubFieldsSupport extends AnnotatedTestFieldSetup<StubRest, RestClient> implements GuiceyConfigurationHook {

    private static final String TEST_RESOURCES_FIELD = "TEST_RESOURCES";

    private static final String STUB_REST_CLIENT_KEY = "STUB_REST_CLIENT_KEY";

    private RestStubsHook restStubs;

    /**
     * Create support.
     */
    public RestStubFieldsSupport() {
        super(StubRest.class, RestClient.class, TEST_RESOURCES_FIELD);
    }

    /**
     * Static lookup for registered stubs rest client. Might be used by other extensions to get access to
     * rest client.
     * <p>
     * Note: stubs rest client is registered AFTER application startup.
     *
     * @param context junit context
     * @return rest client or null if not registered or requested too early
     */
    public static Optional<RestClient> lookupRestClient(final ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void configure(final GuiceBundle.Builder builder) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void registerHooks(final TestExtension extension) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void fieldDetected(final ExtensionContext context, final AnnotatedField<StubRest, RestClient> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected <K> void initializeField(final AnnotatedField<StubRest, RestClient> field, final RestClient userValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void beforeValueInjection(final EventContext context, final AnnotatedField<StubRest, RestClient> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected RestClient injectFieldValue(final EventContext context, final AnnotatedField<StubRest, RestClient> field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings({ "PMD.SystemPrintln", "MultipleStringLiterals", "PMD.ConsecutiveLiteralAppends" })
    protected void report(final EventContext context, final List<AnnotatedField<StubRest, RestClient>> annotatedFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void beforeTest(final EventContext context, final AnnotatedField<StubRest, RestClient> field, final RestClient value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void afterTest(final EventContext context, final AnnotatedField<StubRest, RestClient> field, final RestClient value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private StubRestConfig getConfig(final StubRest annotation, final boolean debug) {
        final StubRestConfig config = new StubRestConfig();
        Collections.addAll(config.getResources(), annotation.value());
        Collections.addAll(config.getDisableResources(), annotation.disableResources());
        Collections.addAll(config.getJerseyExtensions(), annotation.jerseyExtensions());
        config.setDisableAllJerseyExtensions(annotation.disableAllJerseyExtensions());
        config.setDisableDropwizardExceptionMappers(annotation.disableDropwizardExceptionMappers());
        Collections.addAll(config.getDisableJerseyExtensions(), annotation.disableJerseyExtensions());
        config.setLogRequests(annotation.logRequests());
        config.setContainer(annotation.container());
        config.setDebug(debug);
        return config;
    }
}
